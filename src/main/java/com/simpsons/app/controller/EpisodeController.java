package com.simpsons.app.controller;

import com.simpsons.app.dto.EpisodeDTO;
import com.simpsons.app.dto.EpisodeSmallDTO;
import com.simpsons.app.service.EpisodeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
@Validated
@RequestMapping("api/episodes")
public class EpisodeController {

    private final EpisodeService episodeService;

    @GetMapping("/{id}")
    public ResponseEntity<EpisodeDTO> getById(@PathVariable @Positive Long id){
        EpisodeDTO dto = episodeService.findById(id);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<List<EpisodeSmallDTO>> getAllSmall() {
        List<EpisodeSmallDTO> episodes = episodeService.findAllSmall();
        return new ResponseEntity<>(episodes, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<EpisodeDTO> create(@Valid @RequestBody EpisodeDTO dto) {
        EpisodeDTO newEpisode = episodeService.create(dto);
        return new ResponseEntity<>(newEpisode, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EpisodeDTO> update(@PathVariable @Positive Long id, @Valid @RequestBody EpisodeDTO dto) {
        EpisodeDTO updateEpisode = episodeService.update(id, dto);
        return new ResponseEntity<>(updateEpisode, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        episodeService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
