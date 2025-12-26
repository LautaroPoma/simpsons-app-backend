package com.simpsons.app.dto;

import jakarta.validation.constraints.Min;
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
public class EpisodeDTO {

    private Long id;

    @NotBlank(message = "El titulo del episodio es obligatorio")
    private String title;

    private String description;

    @NotNull(message = "El numero de episodio es obligatorio")
    @Min(value = 0, message = "El episodio no puede ser negativo")
    private Integer episodeNumber;

    private String imageUrl;
}
