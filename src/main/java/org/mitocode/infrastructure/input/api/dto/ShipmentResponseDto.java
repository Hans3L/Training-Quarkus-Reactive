package org.mitocode.infrastructure.input.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@RegisterForReflection
public record ShipmentResponseDto (
        // 1. Identificadores Generados
        UUID shipmentCode,
        String trackingNumber, // Ej: "SH-2026-XYZ" (Lógica de negocio)

        // 2. Estado del Proceso
        String status, // "PENDING"

        // 3. Fechas de Auditoría
        LocalDateTime createdAt,

        // 4. Datos del Negocio (Devolvemos lo que nos mandaron, confirmado)
        String originAddress,
        String destinationAddress,
        List<ItemResponseDto> items
) {

}
