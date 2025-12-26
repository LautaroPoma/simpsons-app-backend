package com.simpsons.app.mapper;

import com.simpsons.app.dto.PhraseDTO;
import com.simpsons.app.dto.PhraseSmallDTO;
import com.simpsons.app.entity.Phrase;
import org.springframework.stereotype.Component;

@Component
public class PhraseMapper {

    public PhraseDTO toDTO(Phrase entity) {

        if (entity == null) return null;

        PhraseDTO dto = new PhraseDTO();

        dto.setId(entity.getId());
        dto.setText(entity.getText());

        if (entity.getCharacter() != null) {
            dto.setCharacterId(entity.getCharacter().getId());
        }

        return dto;
    }

    public PhraseSmallDTO toSmallDTO(Phrase entity) {

        if (entity == null) return null;

        PhraseSmallDTO dto = new PhraseSmallDTO();

        dto.setId(entity.getId());
        dto.setText(entity.getText());

        return dto;
    }

    public Phrase toEntity(PhraseDTO dto) {

        if (dto == null) return null;

        Phrase entity = new Phrase();

        entity.setId(dto.getId());
        entity.setText(dto.getText());

        return entity;
    }
}
