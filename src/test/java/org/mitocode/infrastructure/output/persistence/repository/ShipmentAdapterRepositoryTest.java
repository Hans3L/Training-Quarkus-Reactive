package org.mitocode.infrastructure.output.persistence.repository;

import io.quarkus.hibernate.reactive.panache.PanacheQuery;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.mockito.InjectSpy;
import io.quarkus.test.vertx.RunOnVertxContext;
import io.quarkus.test.vertx.UniAsserter;
import io.smallrye.mutiny.Uni;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mitocode.domain.model.entities.Shipment;
import org.mockito.Mockito;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

@QuarkusTest
class ShipmentAdapterRepositoryTest {

    @InjectSpy
    ShipmentAdapterRepository repository;


    @Test
    @RunOnVertxContext
    public void testFindByCodeSuccess(UniAsserter asserter) {
        String uuidString = "550e8400-e29b-41d4-a716-446655440000";
        UUID uuid = UUID.fromString(uuidString);

        Shipment shipment = new Shipment();
        shipment.setCode(uuid);

        PanacheQuery<Shipment> queryMock = Mockito.mock(PanacheQuery.class);
        Mockito.when(queryMock.firstResult()).thenReturn(Uni.createFrom().item(shipment));

        Mockito.doReturn(queryMock)
                .when(repository).find(eq("code"), any(Object.class));

        asserter.assertThat(() ->
                repository.findByCode(uuidString),
                result -> {
                    Assertions.assertNotNull(result);
                    Assertions.assertEquals(uuid, result.getCode());
            });
    }

    @Test
    @RunOnVertxContext
    public void testFindByCodeInvalidFormat(UniAsserter asserter) {
        String invalidCode = "no-es-un-uuid";

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            repository.findByCode(invalidCode);
        });
    }

}