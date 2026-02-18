package org.mitocode.domain.repositories;

import io.smallrye.mutiny.Uni;
import org.mitocode.infrastructure.input.api.dto.AuthResponseDto;
import org.mitocode.infrastructure.input.api.dto.LoginRequestDto;
import org.mitocode.infrastructure.input.api.dto.RegisterRequestDto;

public interface AuthRepository {

    Uni<AuthResponseDto> login(LoginRequestDto requestDto);
    Uni<Void> register(RegisterRequestDto requestDto);
}
