package org.mitocode.application;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.quarkus.hibernate.reactive.panache.common.WithTransaction;
import io.smallrye.mutiny.Multi;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.mitocode.domain.model.entities.DeliveryPerson;
import org.mitocode.domain.model.entities.Shipment;
import org.mitocode.domain.model.enums.ErrorType;
import org.mitocode.domain.model.enums.ShipmentStatus;
import org.mitocode.domain.model.enums.TransportType;
import org.mitocode.domain.repositories.DeliveryPersonRepository;
import org.mitocode.domain.repositories.ShipmentRepository;
import org.mitocode.infrastructure.exception.BusinessException;
import org.mitocode.infrastructure.input.api.dto.*;
import org.mitocode.infrastructure.mapper.DeliveryPersonMapper;
import org.mitocode.infrastructure.mapper.ShipmentMapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@ApplicationScoped
public class ShipmentService {

    ShipmentRepository shipmentRepository;
    DeliveryPersonRepository deliveryPersonRepository;
    ShipmentMapper shipmentMapper;
    DeliveryPersonMapper deliveryPersonMapper;

    public ShipmentService(ShipmentRepository shipmentRepository,
                           DeliveryPersonRepository deliveryPersonRepository,
                           ShipmentMapper shipmentMapper,
                           DeliveryPersonMapper deliveryPersonMapper) {

        this.shipmentRepository = shipmentRepository;
        this.deliveryPersonRepository = deliveryPersonRepository;
        this.shipmentMapper = shipmentMapper;
        this.deliveryPersonMapper = deliveryPersonMapper;
    }

    //flujo transaccional declarativo
    @WithTransaction
    public Uni<ShipmentResponseDto> createShipment(ShipmentRequestDto shipmentRequestDto) {
        log.info("Creando shipment para cliente: {}", shipmentRequestDto.getCustomerId());

        return Uni
                .createFrom()
                .item(shipmentRequestDto)
                .chain(dto -> {

                    Shipment entity = shipmentMapper.toEntity(shipmentRequestDto);
                    entity.setTrackingNumber(UUID.randomUUID().toString()); // Ejemplo

                    return shipmentRepository.save(entity);
                })
                .map(savedShipment -> shipmentMapper.toResponse(savedShipment));

    }

    public Uni<ShipmentResponseDto> updateShipment(String shipmentCode, ShipmentUpdateDto updateDto) {

        ShipmentResponseDto response = ShipmentResponseDto.builder()
                .shipmentCode(UUID.randomUUID())
                .status("PICKED")
                .build();

        return Uni.createFrom().item(response);
    }


    public Uni<ShipmentResponseDto> assignShipment(String shipmentCode,
                                      AssigmentShipmentRequestDto assigmentShipmentRequestDto) {

        Uni<Shipment> shipmentUni =
                Panache.withSession(() ->
                        shipmentRepository
                                .findByCode(shipmentCode)
                                .onItem()
                                .ifNull()
                                .failWith(() -> new BusinessException(ErrorType.BUSINESS_NOT_FOUND_ERROR, "Orden no encontrada"))
        );

        Uni<DeliveryPerson> deliveryPersonUni =
                Panache.withSession(() ->
                        deliveryPersonRepository
                                .findDeliveryPersonById(assigmentShipmentRequestDto.deliveryPersonId())
                                .onItem()
                                .ifNull()
                                .failWith(() -> new BusinessException(ErrorType.BUSINESS_NOT_FOUND_ERROR, "Repartidor no encontrado"))
                );

        return Uni
                .combine()
                .all()
                .unis(shipmentUni, deliveryPersonUni)
                .asTuple()
                .flatMap(tuple -> {
                    Shipment detachedShipment =  tuple.getItem1();
                    DeliveryPerson detachedDelivery = tuple.getItem2();

                    // flujo transaccional imperativa
                    return Panache.withTransaction(() -> {
                        // Re-conectamos (Merge) el envío a esta nueva transacción
                        return Panache
                                .getSession()
                                .flatMap(session ->
                                        session.merge(detachedShipment)
                                                .chain(managedShipment ->
                                                        session.merge(detachedDelivery)
                                                                .map(managedDelivery -> {
                                                                    // los dos objetos trabajados deben de pertenecer a
                                                                    // la misma sesión activa si es que
                                                                    managedShipment.setDeliveryPerson(managedDelivery);
                                                                    managedShipment.setStatus(ShipmentStatus.ASSIGNED);
                                                                    return managedShipment;
                                                                })
                                                )

                                )
                                // C. Guardamos (Update)
                                .flatMap(managedShipment ->
                                        // acá ya tenemos como adjuntos(attached) en la misma sesion los los objetos:
                                        // detachedDelivery y detachedShipment
                                        shipmentRepository
                                                .update(managedShipment)
                                                .replaceWith(managedShipment)
                                                // Cuando el update termine exitosamente (aunque no devuelva nada por el Void)
                                                // ignora ese vacío y en su lugar inyecta este objeto managedShipment para
                                                // que retorne
                                )
                                // D. Mapeamos dentro de la transacción (Seguro para Lazy Loading)
                                .map(val -> {

                                    log.info("transacción actualizada:{}",shipmentCode);
                                    return shipmentMapper.toResponse(val);
                                });

                    });
                });

    }

    public Uni<ShipmentResponse<DeliveryPersonResponseDto>> getDeliveryPerson(int page, int limit) {


        // 1. Consultar la lista paginada
        Uni<List<DeliveryPerson>> listUni =
                Panache.withSession(() -> deliveryPersonRepository.findAll(page, limit));

        // 2. Consultar el total
        Uni<Long> countUni = Panache.withSession(() -> deliveryPersonRepository.countResult());

        // 3. Combinamos los resultados
        return Uni
                .combine()
                .all()
                .unis(listUni, countUni)
                .asTuple()
                .map(tuple -> {
                    List<DeliveryPerson> deliveryPersonList = tuple.getItem1();
                    long totalRecords = tuple.getItem2();

                    List<DeliveryPersonResponseDto> dto = deliveryPersonList.stream()
                            .map(entity -> deliveryPersonMapper.toResponse(entity))
                            .toList();

                    ShipmentResponse<DeliveryPersonResponseDto> responseWrapper = new ShipmentResponse<>();
                    responseWrapper.setPage(page);
                    responseWrapper.setElementsByPage(limit);
                    responseWrapper.setElements(dto);
                    responseWrapper.setTotalElements((int) totalRecords); // Cast a int si tu DTO lo pide así

                    return responseWrapper;
                });

    }


}
