package org.mitocode.infrastructure.output.persistence.repository;

import io.quarkus.hibernate.reactive.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Page;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.mitocode.domain.model.entities.DeliveryPerson;
import org.mitocode.domain.repositories.DeliveryPersonRepository;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class DeliveryPersonAdapterRepository implements DeliveryPersonRepository,
        PanacheRepositoryBase<DeliveryPerson, UUID> {

    @Override
    public Uni<List<DeliveryPerson>> findAll(int page, int limit) {
        return findAll().page(Page.of(page - 1, limit)).list();
    }

    @Override
    public Uni<DeliveryPerson> findDeliveryPersonById(UUID id) {
        return findById(id);
    }

    @Override
    public Uni<Long> countResult() {
        return count();
    }
}
