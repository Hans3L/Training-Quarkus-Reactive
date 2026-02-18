package org.mitocode.infrastructure.input.api.dto;

public record RegisterRequestDto(
        String username,
        String password,
        String rol // Ej: "ADMIN", "DELIVERY"
) {}
