package org.mitocode.infrastructure.mapper;

import jakarta.enterprise.context.ApplicationScoped;
import org.mitocode.domain.model.entities.Shipment;
import org.mitocode.domain.model.entities.ShipmentItem;
import org.mitocode.domain.model.enums.ShipmentStatus;
import org.mitocode.infrastructure.input.api.dto.ItemDto;
import org.mitocode.infrastructure.input.api.dto.ItemResponseDto;
import org.mitocode.infrastructure.input.api.dto.ShipmentRequestDto;
import org.mitocode.infrastructure.input.api.dto.ShipmentResponseDto;

import java.util.Collections;
import java.util.List;

@ApplicationScoped
public class ShipmentMapper {

    public Shipment toEntity(ShipmentRequestDto dto) {
        if (dto == null) return null;

        Shipment shipment = new Shipment();
        shipment.setCustomerId(dto.getCustomerId());
        shipment.setOriginAddress(dto.getOriginAddress());
        shipment.setDestinationAddress(dto.getDestinationAddress());
        shipment.setServiceType(dto.getServiceType());

        // Lógica de negocio inicial
        shipment.setStatus(ShipmentStatus.CREATED);

        // --- MAPEO DE LA LISTA (Manual) ---
        if (dto.getItems() != null) {
            List<ShipmentItem> itemsEntities = dto.getItems().stream()
                    .map(itemDto -> toItemEntity(itemDto, shipment)) // Pasamos el padre aquí
                    .toList();

            shipment.setItems(itemsEntities); // Panache/Hibernate manejará el Cascade
        }

        return shipment;
    }

    public ShipmentResponseDto toResponse(Shipment entity) {
        if (entity == null) return null;

        // Convertimos la lista de entidades items a DTOs
        List<ItemResponseDto> itemDtos = entity.getItems() != null
                ? entity.getItems().stream().map(this::toItemResponse).toList()
                : Collections.emptyList();

        return ShipmentResponseDto.builder()
                .shipmentCode(entity.getCode())
                .trackingNumber(entity.getTrackingNumber())
                .status(entity.getStatus().name())
                .createdAt(entity.getCreatedAt())
                .originAddress(entity.getOriginAddress())
                .destinationAddress(entity.getDestinationAddress())
                .items(itemDtos)
                .build();
    }

    // Método auxiliar privado para mapear Items
    private ShipmentItem toItemEntity(ItemDto dto, Shipment parent) {
        ShipmentItem item = new ShipmentItem();
        item.setWeight(dto.weight());
        item.setItemType(dto.itemType());
        item.setFragile(dto.isFragile());

        // ¡CRUCIAL! Vinculación bidireccional manual
        // Sin esto, la FK 'shipment_id' en la tabla hija quedaría NULL
        item.setShipment(parent);

        return item;
    }

    private ItemResponseDto toItemResponse(ShipmentItem entity) {
        return new ItemResponseDto(
                entity.getItemType().name(),
                entity.getWeight(),
                entity.isFragile(),
                entity.getCalculatedCost()
        );
    }
}
