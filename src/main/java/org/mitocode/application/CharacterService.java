package org.mitocode.application;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.extern.slf4j.Slf4j;
import org.mitocode.domain.repositories.CharacterRepository;
import org.mitocode.domain.model.entities.CollectionCharacter;
import org.mitocode.infrastructure.input.api.dto.CharacterDtoResponse;

@Slf4j
@ApplicationScoped
public class CharacterService {

    private final CharacterRepository characterRepository;

    public CharacterService(CharacterRepository characterRepository) {
        this.characterRepository = characterRepository;
    }

    public CharacterDtoResponse<CollectionCharacter> searchCharacterById(Long id) {

        CharacterDtoResponse<CollectionCharacter> response = new CharacterDtoResponse<>();
        response.setData(characterRepository.searchById(id));

        return response;
    }
}
