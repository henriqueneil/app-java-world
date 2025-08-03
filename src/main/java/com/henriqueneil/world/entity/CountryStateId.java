package com.henriqueneil.world.entity;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Embeddable
public class CountryStateId {
    private String code;
    private String stateCode;
}
