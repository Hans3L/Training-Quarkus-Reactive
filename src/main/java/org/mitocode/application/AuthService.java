package org.mitocode.application;

import io.quarkus.hibernate.reactive.panache.common.WithTransaction;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;
import lombok.extern.slf4j.Slf4j;
import org.mitocode.domain.repositories.AuthRepository;
import org.mitocode.infrastructure.input.api.dto.AuthResponseDto;
import org.mitocode.infrastructure.input.api.dto.LoginRequestDto;
import org.mitocode.infrastructure.input.api.dto.RegisterRequestDto;

@Slf4j
@ApplicationScoped
public class AuthService {

    private final AuthRepository authRepository;

    public AuthService(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    @WithTransaction
    public Uni<AuthResponseDto> login(LoginRequestDto request) {

        return authRepository.login(request);
    }

    @WithTransaction
    public Uni<Response> register(RegisterRequestDto requestDto) {

        return authRepository
                .register(requestDto)
                .onItem()
                .transform(v -> Response.status(Response.Status.CREATED).build());
    }
}
