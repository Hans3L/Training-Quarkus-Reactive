package org.mitocode.infrastructure.input.api.rest;

import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.mitocode.application.AuthService;
import org.mitocode.infrastructure.input.api.dto.LoginRequestDto;
import org.mitocode.infrastructure.input.api.dto.RegisterRequestDto;

@Path("/mitocode/api/v1/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthController {

    AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @POST
    @Path("/login")
    public Uni<Response> login(LoginRequestDto request) {
        return authService.login(request)
                .onItem().transform(dto -> Response.ok(dto).build());
    }

    @POST
    @Path("/register")
    public Uni<Response> register(RegisterRequestDto request) {
        return authService.register(request);
    }
}
