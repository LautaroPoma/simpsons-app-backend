package com.simpsons.app.service;

import com.simpsons.app.dto.CharacterDTO;
import com.simpsons.app.dto.CharacterSmallDTO;
import com.simpsons.app.entity.Character;
import com.simpsons.app.entity.City;
import jakarta.persistence.EntityNotFoundException;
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

        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (dto.getOccupation() == null || dto.getOccupation().isBlank()) {
            throw new IllegalArgumentException("La ocupación es obligatoria");
        }

        if (dto.getAge() == null) {
            throw new IllegalArgumentException("La Edad es obligatoria");
        }

        if (dto.getGender() == null) {
            throw new IllegalArgumentException("El género es obligatorio");
        }

        if (dto.getStatus() == null) {
            throw new IllegalArgumentException("El estado es obligatorio");
        }

        if (dto.getCityId() == null) {
            throw new IllegalArgumentException("El personaje debe tener una ciudad");
        }

        City city = cityRepository.findById(dto.getCityId())
                .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada"));

        Character entity = characterMapper.toEntity(dto);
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

        if (!cityRepository.existsById(cityId)) {
            throw new EntityNotFoundException("Ciudad no encontrada");
        }

        return characterRepository.findByCityId(cityId)
                .stream()
                .map(characterMapper::toSmallDto)
                .toList();
    }

    public CharacterDTO findById(Long id) {

        Character entity = characterRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Personaje no encontrado"));

        return characterMapper.toDto(entity);
    }

    public CharacterDTO update(Long id, CharacterDTO dto) {

        Character existing = characterRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Personaje no encontrado"));

        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (dto.getOccupation() == null || dto.getOccupation().isBlank()) {
            throw new IllegalArgumentException("La ocupación es obligatoria");
        }

        if (dto.getAge() == null) {
            throw new IllegalArgumentException("La Edad es obligatoria");
        }

        if (dto.getGender() == null) {
            throw new IllegalArgumentException("El género es obligatorio");
        }

        if (dto.getStatus() == null) {
            throw new IllegalArgumentException("El estado es obligatorio");
        }

        if (dto.getCityId() == null) {
            throw new IllegalArgumentException("El personaje debe tener una ciudad");
        }

        City city = cityRepository.findById(dto.getCityId())
                .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada"));

        existing.setName(dto.getName());
        existing.setOccupation(dto.getOccupation());
        existing.setGender(dto.getGender());
        existing.setAge(dto.getAge());
        existing.setStatus(dto.getStatus());
        existing.setImgUrl(dto.getImgUrl());
        existing.setPhrase(dto.getPhrase());
        existing.setCity(city);

        return characterMapper.toDto(characterRepository.save(existing));
    }


    public void delete(Long id) {

        if (!characterRepository.existsById(id)) {
            throw new EntityNotFoundException("Personaje no encontrado");
        }

        characterRepository.deleteById(id);
    }
}
