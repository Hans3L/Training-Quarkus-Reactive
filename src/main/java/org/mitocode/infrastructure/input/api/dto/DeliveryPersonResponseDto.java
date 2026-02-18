package org.mitocode.infrastructure.input.api.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;
import org.mitocode.domain.model.enums.TransportType;
@RegisterForReflection
public record DeliveryPersonResponseDto (
        String documentNumber,
        String firstName,
        String lastName,
        String licensePlate,
        String phone,
        String email,
        TransportType transportType
) { }
