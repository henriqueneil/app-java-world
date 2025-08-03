package com.henriqueneil.world.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

@Getter
@Setter
@Builder
@ToString
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class CountryLanguageId {
    private String code;
    private String language;
}
