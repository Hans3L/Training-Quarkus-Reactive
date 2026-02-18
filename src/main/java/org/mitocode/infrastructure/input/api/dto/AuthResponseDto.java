package org.mitocode.infrastructure.input.api.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record AuthResponseDto (
        String token,
        String tokenType,   // "Bearer"
        long expiresIn,     // Segundos hasta que expire (ej: 3600)
        String username     // Opcional: útil para mostrar "Hola Pepito" en el navbar
) {}
