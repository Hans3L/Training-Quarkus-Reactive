package org.mitocode.domain.model.entities;

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.mitocode.domain.model.enums.ServiceType;
import org.mitocode.domain.model.enums.ShipmentStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "shipments")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class Shipment extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID code;

    @Column(name = "customer_id", nullable = false, unique = true)
    public String customerId;

    // Relación Many-to-One: Muchos envíos pueden ser llevados por un conductor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "delivery_person_id")
    public DeliveryPerson deliveryPerson;

    @Builder.Default // obligar a Lombok a respetar la inicialización que tú definiste en la variable
    @OneToMany(mappedBy = "shipment", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<ShipmentItem> items = new ArrayList<>();

    @Column(name = "tracking_number", nullable = false, unique = true)
    public String trackingNumber;

    @Enumerated(EnumType.STRING)
    public ShipmentStatus status; // CREATED, ASSIGNED, PICKED_UP ...

    @Enumerated(EnumType.STRING)
    @Column(name = "service_type")
    public ServiceType serviceType;

    @Column(name = "origin_address", columnDefinition = "TEXT")
    public String originAddress;

    @Column(name = "destination_address", columnDefinition = "TEXT")
    public String destinationAddress;

    @Column(name = "pickup_time")
    public LocalDateTime pickupTime;

    @CreationTimestamp
    @Column(name = "created_at")
    public LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    public LocalDateTime updatedAt;


}
