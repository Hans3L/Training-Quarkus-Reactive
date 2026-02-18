package org.mitocode.infrastructure.input.api.rest;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.mitocode.application.CharacterService;

@Path("/api/v1/character")
public class CollectionCharacterController {

    private final CharacterService characterService;

    public CollectionCharacterController(CharacterService characterService) {
        this.characterService = characterService;
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response searchCharacterByID(@PathParam("id") Long id) {
        return Response
                .ok(characterService.searchCharacterById(id))
                .build();
    }
}
