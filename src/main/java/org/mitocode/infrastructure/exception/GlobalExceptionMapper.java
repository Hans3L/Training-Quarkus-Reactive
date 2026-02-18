package org.mitocode.infrastructure.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import lombok.extern.slf4j.Slf4j;
import org.mitocode.domain.model.enums.ErrorType;
import org.mitocode.infrastructure.input.api.dto.ErrorResponse;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Throwable> {

    @Override
    public Response toResponse(Throwable throwable) {

        // 1. Logueamos el error real en el servidor (para que tú lo veas)
        log.error("Error no controlado capturado: ", throwable);

        return Response
                .status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(ErrorResponse
                        .builder()
                        .errorId(UUID.randomUUID().toString())
                        .typeError(ErrorType.GENERIC_ERROR.name())
                        .message(ErrorType.GENERIC_ERROR.getDescription())
                        .status(ErrorType.GENERIC_ERROR.getStatus().getStatusCode())
                        .timestamp(LocalDateTime.now())
                        .build())
                .build();
    }
}
