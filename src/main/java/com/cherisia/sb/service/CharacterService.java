package com.cherisia.sb.service;

import com.cherisia.sb.dto.CharacterCreateRequest;
import com.cherisia.sb.dto.CharacterResponse;
import com.cherisia.sb.entity.Character;
import com.cherisia.sb.repository.CharacterRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CharacterService {

    private final CharacterRepository characterRepository;

    @Transactional
    public CharacterResponse createCharacter(CharacterCreateRequest request) {
        Character entity = Character.builder()
                .name(request.getName())
                .characterClass(request.getCharacterClass())
                .level(request.getLevel())
                .specPoint(request.getSpecPoint())
                .build();

        Character saved = characterRepository.save(entity);

        return CharacterResponse.builder()
                .idx(saved.getIdx())
                .name(saved.getName())
                .characterClass(saved.getCharacterClass())
                .level(saved.getLevel())
                .specPoint(saved.getSpecPoint())
                .build();
    }
}
