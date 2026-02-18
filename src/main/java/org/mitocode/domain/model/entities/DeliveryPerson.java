package org.mitocode.domain.model.entities;

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.mitocode.domain.model.enums.TransportType;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "delivery_persons")
@Getter
@Setter
@Builder             // <--- 1. Permite .builder()
@AllArgsConstructor  // <--- 2. Requerido por @Builder
@NoArgsConstructor   // <--- 3. Requerido por JPA
public class DeliveryPerson extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(name = "document_number", nullable = false, unique = true)
    public String documentNumber;

    @Column(name = "first_name")
    public String firstName;

    @Column(name = "last_name")
    public String lastName;

    @Column(unique = true)
    public String email;
    public String phone;

    @Enumerated(EnumType.STRING)
    @Column(name = "transport_type")
    public TransportType transportType;

    @Column(name = "license_plate")
    public String licensePlate;
    public boolean available = true;

    // Auditoría automática de Hibernate
    @CreationTimestamp
    @Column(name = "created_at")
    public LocalDateTime createdAt;
}
