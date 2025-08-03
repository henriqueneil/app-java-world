package com.henriqueneil.world.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Country {
    private String code;
    private String name;
    private String capital;
    private String currency;
    private String continent;

    private Long population;
    private LocalDate independenceDay;

    private List<State> states;
    private List<Language> languages;
}
