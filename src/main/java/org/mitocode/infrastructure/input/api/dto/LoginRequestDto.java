package org.mitocode.infrastructure.input.api.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDto(
        @NotBlank(message = "El campo email no puede ser vacio, en blanco o nulo")
        String username,

        @NotBlank(message = "El campo password no puede ser vacio, en blanco o nulo")
        String password
) { }
