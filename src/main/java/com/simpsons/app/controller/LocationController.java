package com.simpsons.app.controller;

import com.simpsons.app.dto.LocationDTO;
import com.simpsons.app.dto.LocationSmallDTO;
import com.simpsons.app.service.LocationService;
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
@RequestMapping("api/locations")
@Validated
public class LocationController {

    private final LocationService locationService;

    @GetMapping("/{id}")
    public ResponseEntity<LocationDTO> getById(@PathVariable @Positive Long id){
        LocationDTO dto = locationService.findById(id);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<List<LocationSmallDTO>> getAllSmall() {
        List<LocationSmallDTO> locations = locationService.findAllSmall();
        return new ResponseEntity<>(locations, HttpStatus.OK);
    }

    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<LocationSmallDTO>> getByCity( @PathVariable @Positive Long cityId) {
        List<LocationSmallDTO> locations = locationService.findByCity(cityId);
        return new ResponseEntity<>(locations, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<LocationDTO> create( @Valid @RequestBody LocationDTO dto) {
        LocationDTO newLocation = locationService.create(dto);
        return new ResponseEntity<>(newLocation, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LocationDTO> update(@PathVariable @Positive Long id, @Valid @RequestBody LocationDTO dto) {
        LocationDTO updateLocation = locationService.update(id, dto);
        return new ResponseEntity<>(updateLocation, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) {
        locationService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
