package org.mitocode.application;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.vertx.RunOnVertxContext;
import io.quarkus.test.vertx.UniAsserter;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mitocode.domain.model.entities.DeliveryPerson;
import org.mitocode.domain.model.entities.Shipment;
import org.mitocode.domain.repositories.DeliveryPersonRepository;
import org.mitocode.domain.repositories.ShipmentRepository;
import org.mitocode.infrastructure.input.api.dto.ShipmentRequestDto;
import org.mitocode.infrastructure.input.api.dto.ShipmentResponseDto;
import org.mitocode.infrastructure.mapper.DeliveryPersonMapper;
import org.mitocode.infrastructure.mapper.ShipmentMapper;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

@QuarkusTest
class ShipmentServiceTest {

    @Inject
    ShipmentService shipmentService;

    @InjectMock
    ShipmentRepository shipmentRepository;

    @InjectMock
    DeliveryPersonRepository deliveryPersonRepository;

    @InjectMock
    DeliveryPersonMapper deliveryPersonMapper;

    @InjectMock
    ShipmentMapper shipmentMapper;

    @Test
    @RunOnVertxContext // asegurarnos de tener esto (o en la clase)
    public void testCreateShipmentSuccess(UniAsserter asserter) {

        ShipmentRequestDto requestDto = new ShipmentRequestDto();
        requestDto.setCustomerId("CU01");

        Shipment shipmentEntity = new Shipment();
        shipmentEntity.setCustomerId("CU01");

        ShipmentResponseDto responseDto = ShipmentResponseDto.builder()
                .shipmentCode(UUID.randomUUID())
                .status("CREATED")
                .build();

        Mockito.when(shipmentMapper.toEntity(any())).thenReturn(shipmentEntity);
        Mockito.when(shipmentRepository.save(any())).thenReturn(Uni.createFrom().item(shipmentEntity));
        Mockito.when(shipmentMapper.toResponse(any())).thenReturn(responseDto);

        asserter.assertThat(
                () -> shipmentService.createShipment(requestDto),
                response -> {
                    Assertions.assertNotNull(response);
                    Assertions.assertEquals("CREATED", response.status());
                    Assertions.assertEquals(responseDto, response);
                }
        );
    }

    @Test
    @RunOnVertxContext
    public void testGetDeliveryPersonSuccess(UniAsserter asserter) {

        // 1. DATA
        int page = 1;
        int limit = 10;
        long totalRecords = 2L;

        DeliveryPerson person1 = new DeliveryPerson(); person1.setId(UUID.randomUUID());
        DeliveryPerson person2 = new DeliveryPerson(); person2.setId(UUID.randomUUID());

        List<DeliveryPerson> entityList = List.of(person1, person2);

        Mockito.when(deliveryPersonRepository.findAll(page, limit))
                .thenReturn(Uni.createFrom().item(entityList));

        Mockito.when(deliveryPersonRepository.countResult())
                .thenReturn(Uni.createFrom().item(totalRecords));

        try (MockedStatic<Panache> panacheMock = Mockito.mockStatic(Panache.class)) {

            panacheMock.when(() -> Panache.withSession(any()))
                    .thenAnswer(invocation -> {
                        java.util.function.Supplier<Uni<?>> supplier = invocation.getArgument(0);
                        return supplier.get();
                    });

            // 4. EJECUCIÓN
            asserter.assertThat(
                    () -> shipmentService.getDeliveryPerson(page, limit),
                    response -> {
                        Assertions.assertNotNull(response);
                        Assertions.assertEquals(2, response.getElements().size());
                        Assertions.assertEquals(2, response.getTotalElements());
                    }
            );
        }



    }

}