package org.mitocode.infrastructure.input.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.mitocode.domain.model.enums.ItemType;

import java.math.BigDecimal;

public record  ItemDto(
        @NotNull(message = "El peso es obligatorio")
        @DecimalMin(value = "0.01", message = "El peso debe ser mayor a 0")
        BigDecimal weight,

        @NotNull(message = "El tipo de ítem es obligatorio")
        ItemType itemType,

        @JsonProperty("isFragile")
        @Schema(description = "Indica si el contenido se rompe con facilidad", defaultValue = "false")
        boolean isFragile
) {

}
