package org.mitocode.infrastructure.output.api.repository;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.RestClientBuilder;
import org.mitocode.domain.repositories.CharacterRepository;
import org.mitocode.domain.model.entities.CollectionCharacter;
import org.mitocode.infrastructure.output.api.dto.DragonBallCharacterResponse;

import java.net.URI;
import java.util.concurrent.TimeUnit;

@Slf4j
@ApplicationScoped
public class DragonBallCharactersImpl implements CharacterRepository {

    @ConfigProperty(name = "dragonball.api.url")
    String baseUri;

    private DragonBallRestClientDefinition dragonBallRestClientDefinition;

    @PostConstruct
    public void init() {
        this.dragonBallRestClientDefinition = RestClientBuilder
                .newBuilder()
                .baseUri(URI.create(baseUri))
                .connectTimeout(2, TimeUnit.SECONDS)
                .readTimeout(2, TimeUnit.SECONDS)
                .build(DragonBallRestClientDefinition.class);
    }

    @Override
    public CollectionCharacter searchById(Long id) {

        DragonBallCharacterResponse dto =
                dragonBallRestClientDefinition.getCharacterById(id);

        log.info("dto response:{}",dto);

        return CollectionCharacter.builder()
                .id(dto.getId())
                .name(dto.getName())
                .race(dto.getRace())
                .maxKi(dto.getMaxKi())
                .image(dto.getImage())
                .affiliation(dto.getAffiliation())
                .build();
    }




}
