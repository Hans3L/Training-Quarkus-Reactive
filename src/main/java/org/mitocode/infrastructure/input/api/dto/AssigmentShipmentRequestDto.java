package org.mitocode.infrastructure.input.api.dto;

import jakarta.validation.constraints.NotNull;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.util.UUID;

@Schema(name = "AssigmentShipmentRequestDto")
public record AssigmentShipmentRequestDto(

        @Schema(
                description = "identificador de la persona que entregará el pedido",
                example = "d83cd42d-df1e-4ff0-a209-a77935b04468"
        )
        @NotNull(message = "El ID del repartidor es obligatorio")
        UUID deliveryPersonId
)
{ }
