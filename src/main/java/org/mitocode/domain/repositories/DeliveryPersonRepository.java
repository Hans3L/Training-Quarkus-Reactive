package org.mitocode.domain.repositories;

import io.smallrye.mutiny.Uni;
import org.mitocode.domain.model.entities.DeliveryPerson;

import java.util.List;
import java.util.UUID;

public interface DeliveryPersonRepository {

    Uni<List<DeliveryPerson>> findAll(int page, int limit);
    Uni<DeliveryPerson> findDeliveryPersonById(UUID id);
    Uni<Long> countResult();
}
