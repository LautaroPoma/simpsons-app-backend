package com.simpsons.app.mapper;

import com.simpsons.app.dto.LocationDTO;
import com.simpsons.app.dto.LocationSmallDTO;
import com.simpsons.app.entity.Location;
import org.springframework.stereotype.Component;

@Component
public class LocationMapper {

    public LocationDTO toDto(Location location) {
        if (location == null) return null;

        LocationDTO dto = new LocationDTO();
        dto.setId(location.getId());
        dto.setDescription(location.getDescription());
        dto.setImageUrl(location.getImageUrl());
        dto.setName(location.getName());

        if (location.getCity() != null) {
            dto.setCityId(location.getCity().getId());
            dto.setCityName(location.getCity().getName());
        }

        return dto;
    }

    public LocationSmallDTO toSmallDto(Location location){

        if (location == null) return null;

        LocationSmallDTO dto = new LocationSmallDTO();

        dto.setId(location.getId());
        dto.setImageUrl(location.getImageUrl());
        dto.setName(location.getName());

        return dto;
    }

    public Location toEntity(LocationDTO dto){

        if(dto == null ) return null;

        Location entity = new Location();

        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setImageUrl(dto.getImageUrl());
        entity.setDescription(dto.getDescription());

        return entity;
    }
}
