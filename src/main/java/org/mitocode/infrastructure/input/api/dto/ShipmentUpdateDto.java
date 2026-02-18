package org.mitocode.infrastructure.input.api.dto;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Setter
@Getter
@ToString
public class ShipmentUpdateDto {

    @Schema(
            description = "Nueva dirección de destino. Si se envía, debe ser detallada.",
            example = "Av. Paseo de la República 3450, San Isidro",
            minLength = 5 // Mapea visualmente el @Size(min=5) en Swagger
    )
    @Size(min = 5, message = "La dirección debe ser válida")
    @Size(min = 5, message = "La dirección debe ser válida")
    private String destinationAddress;

    @Schema(
            description = "Nombre del destinatario (opcional para actualizar)",
            example = "Carlos Mendoza"
    )
    private String recipientName;

    @Schema(
            description = "Teléfono de contacto (opcional para actualizar)",
            example = "+51 987654321"
    )
    private String recipientPhone;

    @Schema(
            description = "Notas adicionales para el conductor (referencias, timbre, etc.)",
            example = "Tocar el intercomunicador 201. Dejar en recepción."
    )
    private String specialInstructions;

    private String status;
}
