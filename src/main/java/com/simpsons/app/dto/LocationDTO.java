package com.simpsons.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class LocationDTO {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    private String description;
    private String imageUrl;

    @NotNull(message = "La ubicacion debe tener una ciudad")
    private Long cityId;

    private String cityName;
}
