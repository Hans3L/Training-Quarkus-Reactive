package org.mitocode.infrastructure.input.api.rest;

import io.quarkus.test.InjectMock;
import io.quarkus.test.common.http.TestHTTPEndpoint;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.core.MediaType;
import org.junit.jupiter.api.Test;
import org.mitocode.application.ShipmentService;
import org.mitocode.domain.model.entities.Shipment;
import org.mitocode.domain.model.enums.ServiceType;
import org.mitocode.domain.repositories.ShipmentRepository;
import org.mitocode.infrastructure.input.api.dto.AssigmentShipmentRequestDto;
import org.mitocode.infrastructure.input.api.dto.ShipmentRequestDto;
import org.mitocode.infrastructure.input.api.dto.ShipmentResponseDto;
import org.mitocode.infrastructure.input.api.dto.ShipmentUpdateDto;
import org.mitocode.infrastructure.mapper.ShipmentMapper;
import org.mockito.Mockito;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

@TestHTTPEndpoint(ShipmentController.class) // Detecta la ruta @Path e laclase de manera automática
@QuarkusTest
class ShipmentControllerTest {

    @InjectMock
    ShipmentService shipmentService;

    @Test
    @TestSecurity(user="mitocode", roles={"OPERATOR"})
    public void testCreateShipmentSuccess() {

        ShipmentRequestDto requestDto = new ShipmentRequestDto();
        requestDto.setCustomerId("CU10");
        requestDto.setOriginAddress("Avenida javier prado");
        requestDto.setDestinationAddress("destino");
        requestDto.setServiceType(ServiceType.STANDARD);
        requestDto.setRecipientName("recipient");
        requestDto.setRecipientPhone("1234354");

        ShipmentResponseDto responseDto = ShipmentResponseDto.builder()
                .shipmentCode(UUID.randomUUID())
                .status("CREATED")
                .build();

        Mockito.when(shipmentService.createShipment(any(ShipmentRequestDto.class)))
                .thenReturn(Uni.createFrom().item(responseDto));

        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestDto)
                .when()
                .post() // No hace falta poner la URL gracias a @TestHTTPEndpoint
                .then()
                .statusCode(201) // Verificamos el status HTTP
                .body("status", is(201)) // Verificamos el cuerpo del wrapper ShipmentResponse
                .body("data.status", is("CREATED")); // Verificamos el dato interno

    }

    @Test
    @TestSecurity(user="mitocode", roles={"ADMIN"})
    public void testUpdateShipment() {

        String code = "SHP-123";
        ShipmentUpdateDto updateDto = new ShipmentUpdateDto();

        ShipmentResponseDto responseDto = ShipmentResponseDto.builder()
                .status("UPDATED")
                .build();

        Mockito.when(shipmentService.updateShipment(any(), any()))
                .thenReturn(Uni.createFrom().item(responseDto));

        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body(updateDto)
                .when()
                .patch("/" + code) // Concatenamos el ID a la ruta base
                .then()
                .statusCode(200)
                .body("data.status", is("UPDATED"));


    }

    @Test
    @TestSecurity(user="mitocode", roles={"ADMIN"})
    public void testAssignShipmentSuccess() {
        String code = "SHP-123";

        AssigmentShipmentRequestDto request = new AssigmentShipmentRequestDto(UUID.randomUUID());

        ShipmentResponseDto responseDto = ShipmentResponseDto.builder()
                .status("ASSIGNED")
                .build();

        Mockito.when(shipmentService.assignShipment(any(), any()))
                .thenReturn(Uni.createFrom().item(responseDto));

        given()
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .when()
                .post("/{shipmentCode}/assign", code) // RestAssured sustituye {shipmentCode}
                .then()
                .statusCode(200)
                .body("data.status", is("ASSIGNED"));
    }

}