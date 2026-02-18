package org.mitocode.infrastructure.input.api.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.mitocode.domain.model.enums.ServiceType;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "ShipmentRequestDto", description = "Información requerida para crear el pedido a enviar")
public class ShipmentRequestDto {

    @Schema(
            description = "Identificador único del cliente en el sistema",
            example = "CUST-88291",
            required = true // Importante: Marca el campo como obligatorio visualmente
    )
    @NotBlank(message = "El campo customerId no puede ser blanco, vacio o nulo")
    String customerId;

    @Schema(
            description = "Dirección completa de recojo",
            example = "Av. Javier Prado Este 1234, San Isidro, Lima",
            required = true
    )
    @NotBlank(message = "La dirección de origen no puede estar vacía")
    String originAddress;

    @Schema(
            description = "Dirección completa de entrega",
            example = "Calle Los Pinos 456, Miraflores, Lima",
            required = true
    )
    @NotBlank(message = "La dirección de destino no puede estar vacía")
    String destinationAddress;

    @Schema(
            description = "Nombre completo de la persona que recibe",
            example = "Juan Pérez",
            required = true
    )
    @NotBlank(message = "El nombre del destinatario es obligatorio")
    String recipientName;

    @Schema(
            description = "Número telefónico para notificaciones (formato local o internacional)",
            example = "+51 999000111",
            required = true
    )
    @NotBlank(message = "El teléfono de contacto es obligatorio")
    String recipientPhone;

    @Schema(
            description = "Tipo de servicio logístico a contratar",
            example = "EXPRESS",
            required = true,
            type = SchemaType.STRING // Ayuda a confirmar que se espera el texto del enum
    )

    @NotNull(message = "El tipo de servicio es requerido")
    ServiceType serviceType; // ENUM: STANDARD, EXPRESS, SAME_DAY

    List<ItemDto> items;

}
