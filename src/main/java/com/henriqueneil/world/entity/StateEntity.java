package com.henriqueneil.world.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "state")
public class StateEntity {

    @EmbeddedId
    private CountryStateId id;

    private String name;
    private Long population;
    private LocalDate foundationDate;
}
