package com.simpsons.app.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class CityDTO {

    private Long id;
    private String name;
    private String imageUrl;
    private String description;
    private List<CharacterSmallDTO> citizens;
    private List<LocationSmallDTO> locations;
}
