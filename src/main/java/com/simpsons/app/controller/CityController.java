package com.simpsons.app.controller;

import com.simpsons.app.dto.CityDTO;
import com.simpsons.app.dto.CitySmallDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.simpsons.app.service.CityService;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
@Validated
@RequestMapping("api/cities")
public class CityController {

    private final CityService cityService;

    @GetMapping("/{id}")
    public ResponseEntity<CityDTO> getById(@PathVariable @Positive Long id){
        CityDTO dto = cityService.findById(id);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<List<CitySmallDTO>> getAllSmall() {
        List<CitySmallDTO> cities = cityService.findAllSmall();
        return new ResponseEntity<>(cities, HttpStatus.OK);
    }

    @GetMapping("/full")
    public ResponseEntity<List<CityDTO>> getAll() {
        List<CityDTO> cities = cityService.findAll();
        return new ResponseEntity<>(cities, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<CityDTO> create(@Valid @RequestBody CityDTO dto) {
        CityDTO newCity = cityService.create(dto);
        return new ResponseEntity<>(newCity, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CityDTO> update(@PathVariable @Positive Long id, @Valid @RequestBody CityDTO cityDTO) {
        CityDTO updateCity = cityService.update(id, cityDTO);
        return new ResponseEntity<>(updateCity, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        cityService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
