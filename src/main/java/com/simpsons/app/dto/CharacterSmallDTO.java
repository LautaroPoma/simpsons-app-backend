package com.simpsons.app.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CharacterSmallDTO {
    private Long id;
    private String name;
    private String occupation;
    private String imgUrl;
}

