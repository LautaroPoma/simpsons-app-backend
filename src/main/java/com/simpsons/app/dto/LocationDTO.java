package com.simpsons.app.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LocationDTO {

    private Long id;
    private String name;
    private String description;
    private String imageUrl;
    private Long cityId;
    private String cityName;
}
