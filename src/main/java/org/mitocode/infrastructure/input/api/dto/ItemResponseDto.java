package org.mitocode.infrastructure.input.api.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.math.BigDecimal;
@RegisterForReflection
public record ItemResponseDto(
        String itemType,
        BigDecimal weight,
        boolean isFragile,
        BigDecimal calculatedCost // <--- Campo extra que solo existe en la respuesta
) {
}
