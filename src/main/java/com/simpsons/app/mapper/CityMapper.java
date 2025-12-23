package com.simpsons.app.mapper;

import com.simpsons.app.dto.CityDTO;
import com.simpsons.app.dto.CitySmallDTO;
import com.simpsons.app.entity.City;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CityMapper {

    private final CharacterMapper characterMapper;
    private final LocationMapper locationMapper;

    public CityDTO toDto(City entity) {

        if (entity == null) return null;

        CityDTO dto = new CityDTO();

        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setImageUrl(entity.getImageUrl());
        dto.setDescription(entity.getDescription());

        if (entity.getCitizens() != null) {
            dto.setCitizens(
                    entity.getCitizens()
                            .stream()
                            .map(characterMapper::toSmallDto)
                            .toList()
            );
        }
        if (entity.getLocations() != null) {
            dto.setLocations(
                    entity.getLocations().stream()
                            .map(locationMapper::toSmallDto)
                            .toList()
            );
        }

        return dto;
    }

    public CitySmallDTO toSmallDto(City entity) {

        if (entity == null) return null;

        CitySmallDTO dto = new CitySmallDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setImageUrl(entity.getImageUrl());

        return dto;
    }

    public City toEntity(CityDTO dto) {

        if (dto == null) return null;

        City entity = new City();

        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setImageUrl(dto.getImageUrl());
        entity.setDescription(dto.getDescription());

        return entity;
    }
}

