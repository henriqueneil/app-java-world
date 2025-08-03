package com.henriqueneil.world.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class State {
    private String code;
    private String name;
    private String stateCode;

    private Long population;
    private LocalDate foundationDate;
}
