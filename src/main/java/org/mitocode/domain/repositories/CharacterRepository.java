package org.mitocode.domain.repositories;

import org.mitocode.domain.model.entities.CollectionCharacter;

public interface CharacterRepository {

    CollectionCharacter searchById(Long id);
}
