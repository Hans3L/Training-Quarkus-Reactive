package org.mitocode.domain.model.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.*;
import org.mitocode.domain.model.enums.ItemType;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "shipment_items")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentItem extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    // Relación inversa: Cada ítem pertenece a un envío
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shipment_id", nullable = false)
    @JsonIgnore // Importante para evitar bucles infinitos al serializar (si no usas DTOs)
    public Shipment shipment;

    @Enumerated(EnumType.STRING)
    @Column(name = "item_type")
    public ItemType itemType;

    public BigDecimal weight;

    @Column(name = "is_fragile")
    public boolean isFragile;

    // Campo calculado que mencionamos en el ResponseDto
    @Column(name = "calculated_cost")
    public BigDecimal calculatedCost;
}
