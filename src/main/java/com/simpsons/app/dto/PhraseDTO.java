package com.simpsons.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PhraseDTO {

    private Long id;

    @NotBlank(message = "El texto es obligatorio")
    private String text;

    @NotNull(message = "La frase debe tener un personaje")
    private Long characterId;
}
