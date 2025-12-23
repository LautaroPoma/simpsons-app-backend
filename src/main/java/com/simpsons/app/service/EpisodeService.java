package com.simpsons.app.service;

import com.simpsons.app.dto.EpisodeDTO;
import com.simpsons.app.dto.EpisodeSmallDTO;
import com.simpsons.app.entity.Episode;
import com.simpsons.app.mapper.EpisodeMapper;
import com.simpsons.app.repository.EpisodeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EpisodeService {

    private final EpisodeRepository episodeRepository;
    private final EpisodeMapper episodeMapper;

    public EpisodeDTO create(EpisodeDTO dto) {

        if (dto.getTitle() == null || dto.getTitle().isBlank()) {
            throw new IllegalArgumentException("El título del episodio es obligatorio");
        }

        if (dto.getEpisodeNumber() == null || dto.getEpisodeNumber() <= 0) {
            throw new IllegalArgumentException("El número de episodio es inválido");
        }

        Episode entity = episodeMapper.toEntity(dto);

        return episodeMapper.toDto(episodeRepository.save(entity));
    }

    public List<EpisodeSmallDTO> findAllSmall() {
        return episodeRepository.findAll()
                .stream()
                .map(episodeMapper::toSmallDto)
                .toList();
    }

    public EpisodeDTO findById(Long id) {

        Episode entity = episodeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Episodio no encontrado"));

        return episodeMapper.toDto(entity);
    }

    public EpisodeDTO update(Long id, EpisodeDTO dto) {

        Episode existing = episodeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Episodio no encontrado"));

        if (dto.getTitle() == null || dto.getTitle().isBlank()) {
            throw new IllegalArgumentException("El título del episodio es obligatorio");
        }

        if (dto.getEpisodeNumber() == null || dto.getEpisodeNumber() <= 0) {
            throw new IllegalArgumentException("El número de episodio es inválido");
        }

        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setImageUrl(dto.getImageUrl());
        existing.setEpisodeNumber(dto.getEpisodeNumber());

        return episodeMapper.toDto(episodeRepository.save(existing));
    }

    public void delete(Long id) {

        if (!episodeRepository.existsById(id)) {
            throw new EntityNotFoundException("Episode no encontrado");
        }

        episodeRepository.deleteById(id);
    }

}
