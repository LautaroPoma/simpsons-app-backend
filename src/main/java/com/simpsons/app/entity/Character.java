package com.simpsons.app.entity;

import com.simpsons.app.entity.enums.CharacterGender;
import com.simpsons.app.entity.enums.CharacterStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "characters")
public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String occupation;
    private String phrase;

    @Enumerated(EnumType.STRING)
    private CharacterGender gender;

    @Enumerated(EnumType.STRING)
    private CharacterStatus status;

    private Integer age;
    private String imgUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;
}

