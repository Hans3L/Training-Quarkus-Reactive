package org.mitocode.infrastructure.exception;

import jakarta.validation.ConstraintViolationException;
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
public class BusinessExceptionMapper implements ExceptionMapper<BusinessException> {


    @Override
    public Response toResponse(BusinessException e) {
        // 1. Logueamos el error real en el servidor (para que tú lo veas)
        log.error("Error de negocio: ", e);

        return Response
                .status(ErrorType.BUSINESS_NOT_FOUND_ERROR.getStatus().getStatusCode())
                .entity(ErrorResponse
                        .builder()
                        .errorId(UUID.randomUUID().toString())
                        .typeError(ErrorType.BUSINESS_NOT_FOUND_ERROR.name())
                        .message(ErrorType.BUSINESS_NOT_FOUND_ERROR.getDescription())
                        .status(ErrorType.BUSINESS_NOT_FOUND_ERROR.getStatus().getStatusCode())
                        .timestamp(LocalDateTime.now())
                        .build())
                .build();
    }
}
