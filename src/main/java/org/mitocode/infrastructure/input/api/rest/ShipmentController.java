package org.mitocode.infrastructure.input.api.rest;

import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.enums.ParameterIn;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.mitocode.application.ShipmentService;
import org.mitocode.infrastructure.input.api.dto.*;

@Slf4j
@Path("/mitocode/api/v1/shipment")
public class ShipmentController {

    ShipmentService shipmentService;

    public ShipmentController(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(
            summary = "Crear un envío",
            description = "Crea un envío y devuelve el recurso creado."
    )
    @APIResponses({
            @APIResponse(
                    responseCode = "200",
                    description = "Envío creado",
                    content = @Content(
                            schema = @Schema(implementation = ShipmentResponse.class)
                    )
            ),
            @APIResponse(
                    responseCode = "400",
                    description = "Error en solicitud",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            ),
            @APIResponse(
                    responseCode = "401",
                    description = "No tiene autorización",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            ),
            @APIResponse(
                    responseCode = "500",
                    description = "Error de aplicación",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @RolesAllowed({"OPERATOR", "ADMIN"})
    public Uni<Response> createShipment(@Valid ShipmentRequestDto request) {

        return shipmentService
                .createShipment(request)
                .map(dto -> {
                    ShipmentResponse<ShipmentResponseDto> response = new ShipmentResponse<>();
                    response.setData(dto);
                    response.setStatus(201);

                    return Response.status(201).entity(response).build();
                });
    }

    @PATCH
    @Path("/{shipmentCode}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed({"DELIVERY", "ADMIN"})
    public Uni<Response> updateShipment(
            @PathParam("shipmentCode") String shipmentCode,
            @Valid ShipmentUpdateDto updateDto
            ) {

        return shipmentService
                .updateShipment(shipmentCode, updateDto)
                .map(dto -> {

                    ShipmentResponse<ShipmentResponseDto> response = new ShipmentResponse<>();
                    response.setData(dto);
                    response.setStatus(200);

                    return Response.status(200).entity(response).build();

                });

    }

    @POST
    @Path("/{shipmentCode}/assign")
    @RolesAllowed({"PICKER", "ADMIN"})
    public Uni<Response> assignShipment(
            @Parameter(
                    description = "Código único de rastreo del envío",
                    required = true,
                    example = "SHP-2026-8812",
                    in = ParameterIn.PATH // Opcional, Quarkus lo deduce por @PathParam
            )
            @PathParam("shipmentCode") String shipmentCode,
            AssigmentShipmentRequestDto assigmentShipmentRequestDto
    ) {

        return shipmentService
                .assignShipment(shipmentCode, assigmentShipmentRequestDto)
                .map(dto -> {
                    ShipmentResponse<ShipmentResponseDto> response = new ShipmentResponse<>();
                    response.setData(dto);
                    response.setStatus(200);

                    return Response.status(200).entity(response).build();
                });




    }

    @GET
    @Path("/delivery-person")
    @PermitAll
    public Uni<Response> getDeliveryPerson(
            @Parameter(
                    description = "Número de página a consultar",
                    example = "1",
                    schema = @Schema(defaultValue = "1") // ¡Crucial para que Swagger muestre el default!
            )
            @QueryParam("page") @DefaultValue("1")
            @Min(value = 1, message = "La página mínima es 1")
            int page,

            @Parameter(
                    description = "Cantidad de registros por página",
                    example = "10",
                    schema = @Schema(defaultValue = "10", maximum = "100") // Documentamos también el límite visualmente
            )
            @QueryParam("limit") @DefaultValue("10")
            @Min(10)
            @Max(value = 100, message = "No puedes pedir más de 100 registros")
            int limit) {

        return shipmentService
                .getDeliveryPerson(page, limit)
                .map(resp -> Response.ok(resp).build());

    }

}
