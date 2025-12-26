package com.simpsons.app.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CityDTO {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    private String imageUrl;
    private String description;
    private List<CharacterSmallDTO> citizens;
    private List<LocationSmallDTO> locations;
}
