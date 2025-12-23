package com.simpsons.app.dto;

import com.simpsons.app.entity.enums.CharacterGender;
import com.simpsons.app.entity.enums.CharacterStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Setter
@Getter
public class CharacterDTO {

    private Long id;
    private String name;
    private String occupation;
    private CharacterGender gender;
    private Integer age;
    private String imgUrl;
    private String phrase;
    private CharacterStatus status;
    private Long cityId;
    private String cityName;
}
