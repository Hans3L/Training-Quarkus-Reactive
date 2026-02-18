package org.mitocode.infrastructure.output.api.repository;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.mitocode.infrastructure.output.api.dto.DragonBallCharacterResponse;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface DragonBallRestClientDefinition {

    @GET
    @Path("/api/characters/{id}")
    DragonBallCharacterResponse getCharacterById(@PathParam("id") Long id);
}
