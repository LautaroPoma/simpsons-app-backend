package com.simpsons.app.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class EpisodeDTO {

    private Long id;
    private String title;
    private String description;
    private Integer episodeNumber;
    private String imageUrl;
}
