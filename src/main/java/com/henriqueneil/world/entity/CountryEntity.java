package com.henriqueneil.world.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "country")
public class CountryEntity {

    @Id
    private String code;
    private String name;
    private String capital;
    private String currency;
    private String continent;

    private Long population;
    private LocalDate independenceDay;

    @OneToMany(mappedBy = "id.code", fetch = FetchType.LAZY, cascade = {CascadeType.ALL})
    private List<StateEntity> states;

    @OneToMany(mappedBy = "code", fetch = FetchType.LAZY, cascade = {CascadeType.ALL})
    private List<LanguageEntity> languages;

    @LastModifiedDate
    private LocalDateTime lastModified;
}
