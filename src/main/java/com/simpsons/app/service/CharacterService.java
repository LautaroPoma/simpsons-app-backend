package com.simpsons.app.service;

import com.simpsons.app.dto.CharacterDTO;
import com.simpsons.app.dto.CharacterSmallDTO;
import com.simpsons.app.entity.Character;
import com.simpsons.app.entity.City;
import lombok.RequiredArgsConstructor;
import com.simpsons.app.mapper.CharacterMapper;
import org.springframework.stereotype.Service;
import com.simpsons.app.repository.CharacterRepository;
import com.simpsons.app.repository.CityRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CharacterService {

    private final CharacterRepository characterRepository;
    private final CityRepository cityRepository;
    private final CharacterMapper characterMapper;

    public CharacterDTO create(CharacterDTO dto) {
        Character entity = characterMapper.toEntity(dto);

        if (dto.getCity() == null || dto.getCity().getId() == null) {
            throw new RuntimeException("El personaje debe tener una ciudad");
        }

        City city = cityRepository.findById(dto.getCity().getId())
                .orElseThrow(() -> new RuntimeException("Ciudad no encontrada"));

        entity.setCity(city);

        return characterMapper.toDto(characterRepository.save(entity));
    }

    public List<CharacterSmallDTO> findAllSmall() {
        return characterRepository.findAll()
                .stream()
                .map(characterMapper::toSmallDto)
                .toList();
    }

    public List<CharacterSmallDTO> findByCity(Long cityId) {
        return characterRepository.findByCityId(cityId)
                .stream()
                .map(characterMapper::toSmallDto)
                .toList();
    }

    public CharacterDTO findById(Long id) {

        Character entity = characterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Personaje no encontrado"));

        return characterMapper.toDto(entity);
    }

    public CharacterDTO update(Long id, CharacterDTO dto) {
        Character existing = characterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Personaje no encontrado"));

        existing.setName(dto.getName());
        existing.setOccupation(dto.getOccupation());
        existing.setGender(dto.getGender());
        existing.setAge(dto.getAge());
        existing.setStatus(dto.getStatus());
        existing.setImgUrl(dto.getImgUrl());
        existing.setPhrase(dto.getPhrase());

        if (dto.getCity() != null && dto.getCity().getId() != null) {
            City city = cityRepository.findById(dto.getCity().getId())
                    .orElseThrow(() -> new RuntimeException("Ciudad no encontrada"));
            existing.setCity(city);
        }

        return characterMapper.toDto(characterRepository.save(existing));
    }

    public void delete(Long id) {

        if (!characterRepository.existsById(id)) {
            throw new RuntimeException("Personaje no encontrado");
        }

        characterRepository.deleteById(id);
    }
}
