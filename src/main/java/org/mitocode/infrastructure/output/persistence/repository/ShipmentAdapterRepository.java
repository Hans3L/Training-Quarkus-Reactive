package org.mitocode.infrastructure.output.persistence.repository;


import io.quarkus.hibernate.reactive.panache.PanacheRepositoryBase;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.mitocode.domain.model.entities.Shipment;
import org.mitocode.domain.repositories.ShipmentRepository;

import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class ShipmentAdapterRepository implements ShipmentRepository, PanacheRepositoryBase<Shipment, UUID> {

    @Override
    public Uni<Shipment> save(Shipment shipment) {

        return persist(shipment);
    }

    @Override
    public Uni<Shipment> findByCode(String code) {
        return find("code", UUID.fromString(code)).firstResult();
    }

    @Override
    public Uni<Void> update(Shipment shipment) {
        return persist(shipment).replaceWithVoid();
    }
}
