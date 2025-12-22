package com.simpsons.app.mapper;

import com.simpsons.app.dto.EpisodeDTO;
import com.simpsons.app.dto.EpisodeSmallDTO;
import com.simpsons.app.entity.Episode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EpisodeMapper {

    public EpisodeDTO toDto(Episode entity) {

        if (entity == null) return null;

        EpisodeDTO dto = new EpisodeDTO();

        dto.setId(entity.getId());
        dto.setDescription(entity.getDescription());
        dto.setTitle(entity.getTitle());
        dto.setImageUrl(entity.getImageUrl());
        dto.setEpisodeNumber(entity.getEpisodeNumber());

        return dto;
    }

    public EpisodeSmallDTO toSmallDto(Episode entity) {

        if(entity == null) return null;

        EpisodeSmallDTO dto = new EpisodeSmallDTO();

        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setImageUrl(entity.getImageUrl());

        return dto;
    }

    public Episode toEntity(EpisodeDTO dto) {

        if(dto == null) return null;

        Episode entity = new Episode();

        entity.setId(dto.getId());
        entity.setDescription(dto.getDescription());
        entity.setTitle(dto.getTitle());
        entity.setEpisodeNumber(dto.getEpisodeNumber());
        entity.setImageUrl(dto.getImageUrl());

        return entity;
    }
}
