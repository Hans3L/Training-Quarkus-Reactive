package org.mitocode.domain.repositories;

import io.smallrye.mutiny.Uni;
import org.mitocode.domain.model.entities.Shipment;

import java.util.Optional;

public interface ShipmentRepository {

    Uni<Shipment> save(Shipment shipment);
    Uni<Shipment> findByCode(String code);
    Uni<Void> update(Shipment shipment);

}
