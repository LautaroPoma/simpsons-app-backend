package com.simpsons.app.controller;

import com.simpsons.app.dto.CharacterDTO;
import com.simpsons.app.dto.CharacterSmallDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.simpsons.app.service.CharacterService;

import java.util.List;


@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
@Validated
@RequestMapping("/api/characters")
public class CharacterController {

    private final CharacterService characterService;

    @GetMapping("/{id}")
    public ResponseEntity<CharacterDTO> getById(@PathVariable @Positive Long id){
        CharacterDTO dto = characterService.findById(id);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<List<CharacterSmallDTO>> getAllSmall() {
        List<CharacterSmallDTO> chars = characterService.findAllSmall();
        return new ResponseEntity<>(chars, HttpStatus.OK);
    }

    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<CharacterSmallDTO>> getByCity(@PathVariable @Positive Long cityId) {
        List<CharacterSmallDTO> chars = characterService.findByCity(cityId);
        return new ResponseEntity<>(chars, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<CharacterDTO> create(@Valid @RequestBody CharacterDTO dto) {
        CharacterDTO newCharacter = characterService.create(dto);
        return new ResponseEntity<>(newCharacter, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CharacterDTO> update(@PathVariable @Positive Long id, @Valid @RequestBody CharacterDTO dto) {
        CharacterDTO updateCharacter = characterService.update(id, dto);
        return new ResponseEntity<>(updateCharacter, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        characterService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
