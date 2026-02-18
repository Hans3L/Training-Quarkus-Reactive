package org.mitocode.infrastructure.mapper;

import jakarta.enterprise.context.ApplicationScoped;
import org.mitocode.domain.model.entities.DeliveryPerson;
import org.mitocode.infrastructure.input.api.dto.DeliveryPersonResponseDto;

@ApplicationScoped
public class DeliveryPersonMapper {

    // Entity -> ResponseDTO
    public static DeliveryPersonResponseDto toResponse(DeliveryPerson entity) {
        if (entity == null) return null;

        return new DeliveryPersonResponseDto(
                entity.getDocumentNumber(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getLicensePlate(),
                entity.getPhone(),
                entity.getEmail(),
                entity.getTransportType()
        );
    }
}
