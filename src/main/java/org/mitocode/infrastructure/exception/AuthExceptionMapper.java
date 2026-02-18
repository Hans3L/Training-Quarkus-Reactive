package org.mitocode.infrastructure.exception;

import io.quarkus.security.UnauthorizedException;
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
public class AuthExceptionMapper implements ExceptionMapper<UnauthorizedException> {
    @Override
    public Response toResponse(UnauthorizedException e) {
        log.error("Error AuthException: ", e);

        return Response
                .status(ErrorType.UNAUTHORIZED_ERROR.getStatus().getStatusCode())
                .entity(ErrorResponse
                        .builder()
                        .errorId(UUID.randomUUID().toString())
                        .typeError(ErrorType.UNAUTHORIZED_ERROR.name())
                        .message(ErrorType.UNAUTHORIZED_ERROR.getDescription())
                        .status(ErrorType.UNAUTHORIZED_ERROR.getStatus().getStatusCode())
                        .timestamp(LocalDateTime.now())
                        .build())
                .build();
    }
}
