package com.simpsons.app.mapper;

import com.simpsons.app.dto.CharacterDTO;
import com.simpsons.app.dto.CharacterSmallDTO;
import com.simpsons.app.entity.Character;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CharacterMapper {

    private final PhraseMapper phraseMapper;

    public CharacterDTO toDto(Character entity) {

        if (entity == null) return null;

        CharacterDTO dto = new CharacterDTO();

        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setOccupation(entity.getOccupation());
        dto.setGender(entity.getGender());
        dto.setAge(entity.getAge());
        dto.setStatus(entity.getStatus());
        dto.setImgUrl(entity.getImgUrl());
        dto.setPhrase(entity.getPhrase());
        if (entity.getCity() != null) {
            dto.setCityId(entity.getCity().getId());
            dto.setCityName(entity.getCity().getName());
        }
        if (entity.getPhrases() != null) {
            dto.setPhrases(
                    entity.getPhrases()
                            .stream()
                            .map(phraseMapper::toSmallDTO)
                            .toList()
            );
        }

        return dto;
    }

    public CharacterSmallDTO toSmallDto(Character entity) {

        if (entity == null) return null;

        CharacterSmallDTO dto = new CharacterSmallDTO();

        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setOccupation(entity.getOccupation());
        dto.setImgUrl(entity.getImgUrl());

        return dto;
    }

    public Character toEntity(CharacterDTO dto) {

        if (dto == null) return null;

        Character entity = new Character();

        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setOccupation(dto.getOccupation());
        entity.setGender(dto.getGender());
        entity.setAge(dto.getAge());
        entity.setImgUrl(dto.getImgUrl());
        entity.setStatus(dto.getStatus());
        entity.setPhrase(dto.getPhrase());

        return entity;
    }
}

