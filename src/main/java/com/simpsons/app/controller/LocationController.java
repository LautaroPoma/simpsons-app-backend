package com.simpsons.app.controller;

import com.simpsons.app.dto.CharacterSmallDTO;
import com.simpsons.app.dto.LocationDTO;
import com.simpsons.app.dto.LocationSmallDTO;
import com.simpsons.app.service.LocationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("api/locations")
public class LocationController {
    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<LocationDTO> getById(@PathVariable Long id){
        LocationDTO dto = locationService.findById(id);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<List<LocationSmallDTO>> getAllSmall() {
        List<LocationSmallDTO> locations = locationService.findAllSmall();
        return new ResponseEntity<>(locations, HttpStatus.OK);
    }

    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<LocationSmallDTO>> getByCity(@PathVariable Long cityId) {
        List<LocationSmallDTO> locations = locationService.findByCity(cityId);
        return new ResponseEntity<>(locations, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<LocationDTO> create(@RequestBody LocationDTO dto) {
        LocationDTO newLocation = locationService.create(dto);
        return new ResponseEntity<>(newLocation, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LocationDTO> update(@PathVariable Long id, @RequestBody LocationDTO dto) {
        LocationDTO updateLocation = locationService.update(id, dto);
        return new ResponseEntity<>(updateLocation, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        locationService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
