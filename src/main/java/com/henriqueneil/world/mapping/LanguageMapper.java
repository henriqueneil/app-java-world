package com.henriqueneil.world.mapping;

import com.henriqueneil.world.entity.LanguageEntity;
import com.henriqueneil.world.model.Language;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LanguageMapper {

    @Mapping(source = "code", target = "code")
    @Mapping(source = "language", target = "language")
    Language fromEntity(LanguageEntity entity);

    @Mapping(source = "code", target = "code")
    @Mapping(source = "language", target = "language")
    LanguageEntity toEntity(Language language);

    @Mapping(source = "code", target = "code")
    @Mapping(source = "language", target = "language")
    LanguageEntity toEntity(Language language, @MappingTarget LanguageEntity entity);
}
