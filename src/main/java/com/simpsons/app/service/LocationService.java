package com.simpsons.app.service;

import com.simpsons.app.dto.LocationDTO;
import com.simpsons.app.dto.LocationSmallDTO;
import com.simpsons.app.entity.City;
import com.simpsons.app.entity.Location;
import com.simpsons.app.mapper.LocationMapper;
import com.simpsons.app.repository.CityRepository;
import com.simpsons.app.repository.LocationRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final LocationMapper locationMapper;
    private final LocationRepository locationRepository;
    private final CityRepository cityRepository;

    public LocationDTO create(LocationDTO dto) {
        if (dto.getCityId() == null) {
            throw new IllegalArgumentException("La location debe tener una ciudad");
        }

        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre de la location es obligatorio");
        }

        City city = cityRepository.findById(dto.getCityId())
                .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada"));

        Location entity = locationMapper.toEntity(dto);
        entity.setCity(city);

        return locationMapper.toDto(locationRepository.save(entity));
    }

    public List<LocationSmallDTO> findAllSmall() {
        return locationRepository.findAll()
                .stream()
                .map(locationMapper::toSmallDto)
                .toList();
    }

    public LocationDTO findById(Long id) {

        Location entity = locationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Location no encontrado"));

        return locationMapper.toDto(entity);
    }

    public List<LocationSmallDTO> findByCity(Long cityId) {

        if (!cityRepository.existsById(cityId)) {
            throw new EntityNotFoundException("Ciudad no encontrada");
        }

        return locationRepository.findByCityId(cityId)
                .stream()
                .map(locationMapper::toSmallDto)
                .toList();
    }

    public LocationDTO update(Long id, LocationDTO dto) {
        Location existing = locationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Location no encontrada"));

        if (dto.getCityId() == null) {
            throw new IllegalArgumentException("La location debe tener una ciudad");
        }

        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new IllegalArgumentException("El nombre de la location es obligatorio");
        }

        City city = cityRepository.findById(dto.getCityId())
                .orElseThrow(() -> new EntityNotFoundException("Ciudad no encontrada"));

        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setImageUrl(dto.getImageUrl());
        existing.setCity(city);

        return locationMapper.toDto(locationRepository.save(existing));
    }

    public void delete(Long id) {

        if (!locationRepository.existsById(id)) {
            throw new EntityNotFoundException("Location no encontrado");
        }

        locationRepository.deleteById(id);
    }

}
