package com.henriqueneil.world.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

@Getter
@Setter
@Builder
@ToString
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "language")
public class LanguageEntity {
    @Id
    @UuidGenerator
    private String id;
    private String code;
    private String language;
}
