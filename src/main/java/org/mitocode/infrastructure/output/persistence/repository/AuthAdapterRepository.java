package org.mitocode.infrastructure.output.persistence.repository;

import io.quarkus.elytron.security.common.BcryptUtil;
import io.quarkus.hibernate.reactive.panache.PanacheRepositoryBase;
import io.quarkus.hibernate.reactive.panache.common.WithTransaction;
import io.quarkus.security.UnauthorizedException;
import io.smallrye.jwt.build.Jwt;
import io.smallrye.mutiny.Uni;
import io.smallrye.mutiny.infrastructure.Infrastructure;
import io.vertx.core.Context;
import io.vertx.core.Vertx;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.extern.slf4j.Slf4j;
import org.mitocode.domain.model.entities.UserSecurity;
import org.mitocode.domain.repositories.AuthRepository;
import org.mitocode.infrastructure.input.api.dto.AuthResponseDto;
import org.mitocode.infrastructure.input.api.dto.LoginRequestDto;
import org.mitocode.infrastructure.input.api.dto.RegisterRequestDto;

import java.util.Collections;
import java.util.UUID;

@Slf4j
@ApplicationScoped
public class AuthAdapterRepository implements AuthRepository, PanacheRepositoryBase<AuthResponseDto, UUID> {


    @WithTransaction
    @Override
    public Uni<AuthResponseDto> login(LoginRequestDto requestDto) {
        return UserSecurity
                .find("username", requestDto.username())
                .firstResult()
                .onItem().ifNull().failWith(UnauthorizedException::new)
                .onItem()
                .transformToUni(userObj -> {
                    UserSecurity userSecurity = (UserSecurity) userObj;

                    // 1. CAPTURAR EL CONTEXTO ACTUAL (EventLoop)
                    // Guardamos una referencia al hilo "dueño" de la transacción Hibernate
                    Context context = Vertx.currentContext();

                    // 2. Extraer datos (Esto sigue igual, muy bien hecho)
                    String dbPasswordHash = userSecurity.getPassword();
                    String dbUsername = userSecurity.getUsername();
                    String dbRol = userSecurity.getRol();
                    Long dbId = userSecurity.getId();

                    return Uni
                            .createFrom()
                            .item(() -> BcryptUtil.matches(requestDto.password(), dbPasswordHash))
                            .runSubscriptionOn(Infrastructure.getDefaultWorkerPool())
                            .onItem().transform(matches -> {
                                if (!matches) {
                                    throw new UnauthorizedException();
                                }

                                // Generar Token
                                long durationInSecs = 3600;
                                String token = Jwt.issuer("https://mitocode.com")
                                        .upn(dbUsername)
                                        .groups(Collections.singleton(dbRol))
                                        .claim("id_usuario", dbId)
                                        .expiresIn(durationInSecs)
                                        .sign();
                                return new AuthResponseDto(token, "Bearer", durationInSecs, dbUsername);
                            })
                            .emitOn(command -> context.runOnContext(x -> command.run()));

                });
    }
    @WithTransaction
    @Override
    public Uni<Void> register(RegisterRequestDto request) {
        // 1. Capturamos el contexto (hilo) actual de la Base de Datos
        Context context = Vertx.currentContext();

        // 2. Validar si ya existe el usuario (opcional pero recomendado)
        return UserSecurity
                .count("username", request.username())
                .onItem().transformToUni(count -> {
                    if (count > 0) {
                        return Uni.createFrom().failure( new Exception());
                    }

                    // 3. Ir al Worker para hashear la contraseña (CPU intensivo)
                    return Uni.createFrom().item(() -> BcryptUtil.bcryptHash(request.password()))
                            .runSubscriptionOn(Infrastructure.getDefaultWorkerPool())
                            .onItem().transformToUni(hash -> {

                                // 4. Volver al contexto original (EventLoop) para guardar en BD
                                // Usamos context.runOnContext para asegurar que Hibernate reconozca la sesión
                                return Uni.createFrom().emitter(emitter -> {
                                    context.runOnContext(x -> {

                                        // Estamos de vuelta en el hilo seguro. Creamos la entidad.
                                        UserSecurity newUser = new UserSecurity();
                                        newUser.setUsername(request.username()); ;
                                        newUser.setPassword(hash); // Guardamos el hash, NO el texto plano
                                        newUser.setRol(request.rol());

                                        // Guardamos (persist)
                                        newUser.persist()
                                                .subscribe().with(
                                                        success -> emitter.complete(null),
                                                        failure -> emitter.fail(failure)
                                                );
                                    });
                                });
                            });


                });
    }
}
