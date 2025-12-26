package com.simpsons.app.controller;

import com.simpsons.app.dto.PhraseDTO;
import com.simpsons.app.dto.PhraseSmallDTO;
import com.simpsons.app.service.PhraseService;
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
@RequestMapping("/api/phrases")
@Validated
public class PhraseController {

    private final PhraseService phraseService;

    @GetMapping("/{id}")
    public ResponseEntity<PhraseDTO> getById (@PathVariable @Positive Long id) {
        PhraseDTO dto = phraseService.findById(id);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<List<PhraseSmallDTO>> getAllSmall(){
        List<PhraseSmallDTO> list = phraseService.findAllSmall();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<PhraseDTO> create(@Valid @RequestBody PhraseDTO dto ){
        PhraseDTO newPhrase = phraseService.create(dto);

        return new ResponseEntity<>(newPhrase, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PhraseDTO> update(@PathVariable @Positive Long id, @Valid @RequestBody PhraseDTO dto){
        PhraseDTO updatePhrase = phraseService.update(id,dto);

        return new ResponseEntity<>(updatePhrase, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id){

        phraseService.delete(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

}
