package com.simpsons.app.dto;

import com.simpsons.app.entity.enums.CharacterGender;
import com.simpsons.app.entity.enums.CharacterStatus;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CharacterDTO {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    @NotBlank(message = "La ocupación es obligatoria")
    private String occupation;

    @NotNull(message = "El género es obligatorio")
    private CharacterGender gender;

    @NotNull(message = "La edad es obligatoria")
    @Min(value = 0, message = "La edad no puede ser negativa")
    private Integer age;

    private String imgUrl;

    private String phrase;

    @NotNull(message = "El estado es obligatorio")
    private CharacterStatus status;

    @NotNull(message = "El personaje debe tener una ciudad")
    private Long cityId;

    private String cityName;

    private List<PhraseSmallDTO> phrases;
}