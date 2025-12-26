package com.simpsons.app.service;

import com.simpsons.app.dto.PhraseDTO;
import com.simpsons.app.dto.PhraseSmallDTO;
import com.simpsons.app.entity.Character;
import com.simpsons.app.entity.Phrase;
import com.simpsons.app.mapper.PhraseMapper;
import com.simpsons.app.repository.CharacterRepository;
import com.simpsons.app.repository.PhraseRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PhraseService {

    private final PhraseMapper phraseMapper;
    private final PhraseRepository phraseRepository;
    private final CharacterRepository characterRepository;

    public PhraseDTO create(PhraseDTO dto) {

        Phrase phrase = phraseMapper.toEntity(dto);

        Character character = characterRepository.findById(dto.getCharacterId())
                .orElseThrow(() -> new EntityNotFoundException("Personaje no encontrado"));

        phrase.setCharacter(character);

        return phraseMapper.toDTO(phraseRepository.save(phrase));
    }

    public List<PhraseSmallDTO> findAllSmall() {
        return phraseRepository.findAll()
                .stream()
                .map(phraseMapper::toSmallDTO)
                .toList();
    }

    public PhraseDTO findById(Long id) {

        Phrase entity = phraseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Frase no encontrada"));

        return phraseMapper.toDTO(entity);
    }

    public PhraseDTO update(Long id, PhraseDTO dto) {

        Phrase existing = phraseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Frase no encontrada"));

        existing.setText(dto.getText());

        if (dto.getCharacterId() != null) {
            Character character = characterRepository.findById(dto.getCharacterId())
                    .orElseThrow(() -> new EntityNotFoundException("Personaje no encontrado"));

            existing.setCharacter(character);
        }

        return phraseMapper.toDTO(phraseRepository.save(existing));
    }

    public void delete(Long id) {

        if (!phraseRepository.existsById(id)) {
            throw new EntityNotFoundException("Frase no encontrada");
        }

        phraseRepository.deleteById(id);
    }
}

