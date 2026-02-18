package org.mitocode.infrastructure.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.mitocode.domain.model.enums.ErrorType;
import org.mitocode.infrastructure.input.api.dto.ErrorDetailDto;
import org.mitocode.infrastructure.input.api.dto.ErrorResponse;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Provider
public class ValidationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException exception) {
        // Extraemos la lista de errores (pueden ser varios campos a la vez)
        List<ErrorDetailDto> errors = exception.getConstraintViolations().stream()
                .map(violation -> new ErrorDetailDto(
                        obtenerNombreCampo(violation), // Extrae el nombre del campo (ej: "nombre")
                        violation.getMessage()         // El mensaje del DTO (ej: "El nombre es obligatorio")
                ))
                .toList();

        return Response
                .status(Response.Status.BAD_REQUEST)
                .entity(
                        ErrorResponse
                                        .builder()
                                        .errorId(UUID.randomUUID().toString())
                                        .typeError(ErrorType.VALIDATION_ERROR.name())
                                        .message(ErrorType.VALIDATION_ERROR.getDescription())
                                        .status(ErrorType.VALIDATION_ERROR.getStatus().getStatusCode())
                                        .errorDetails(errors)
                                        .timestamp(LocalDateTime.now())
                                        .build()

                )
                .build();
    }

    // Método auxiliar para limpiar el nombre del campo (a veces viene como metodo.arg0.nombre)
    private String obtenerNombreCampo(ConstraintViolation<?> violation) {
        String path = violation.getPropertyPath().toString();
        return path.substring(path.lastIndexOf('.') + 1);
    }


}
