package org.mitocode.domain.model.enums;

import jakarta.ws.rs.core.Response;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
public enum ErrorType {
    VALIDATION_ERROR("V-01", "Error en la validación de datos", Response.Status.BAD_REQUEST),
    GENERIC_ERROR("G-02", "Error interno del sistema. Reintentar más tarde", Response.Status.INTERNAL_SERVER_ERROR),
    BUSINESS_NOT_FOUND_ERROR("B-03", "Valor no encontrado", Response.Status.PRECONDITION_REQUIRED),
    UNAUTHORIZED_ERROR("S-04", "No Autorizado", Response.Status.UNAUTHORIZED),
    FORBIDDEN_ERROR("S-05", "Acceso no Permitido", Response.Status.FORBIDDEN);

    private final String code;
    private final String description;
    private final Response.Status status;
}
