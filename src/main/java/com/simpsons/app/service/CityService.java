package com.simpsons.app.service;

import com.simpsons.app.dto.CityDTO;
import com.simpsons.app.dto.CitySmallDTO;
import com.simpsons.app.entity.City;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import com.simpsons.app.mapper.CityMapper;
import org.springframework.stereotype.Service;
import com.simpsons.app.repository.CityRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityService {

    private final CityRepository cityRepository;
    private final CityMapper cityMapper;

    public CityDTO create(CityDTO dto) {

        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre de la ciudad es obligatorio");
        }

        City city = cityMapper.toEntity(dto);

        return cityMapper.toDto(cityRepository.save(city));
    }


    public List<CitySmallDTO> findAllSmall() {
        return cityRepository.findAll()
                .stream()
                .map(cityMapper::toSmallDto)
                .toList();
    }

    public List<CityDTO> findAll() {
        return cityRepository.findAll()
                .stream()
                .map(cityMapper::toDto)
                .toList();
    }

    public CityDTO findById(Long id) {

        City city = cityRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada"));

        return cityMapper.toDto(city);
    }

    public CityDTO update(Long id, CityDTO dto) {

        City existing = cityRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada"));

        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre de la ciudad es obligatorio");
        }

        existing.setName(dto.getName());
        existing.setImageUrl(dto.getImageUrl());
        existing.setDescription(dto.getDescription());

        return cityMapper.toDto(cityRepository.save(existing));
    }


    public void delete(Long id) {
        City city = cityRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada"));

        if (!city.getCitizens().isEmpty()) {
            throw new RuntimeException("No se puede eliminar una ciudad con ciudadanos.");
        }

        cityRepository.deleteById(id);
    }
}
