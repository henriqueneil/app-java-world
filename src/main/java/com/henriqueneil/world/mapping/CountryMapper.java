package com.henriqueneil.world.mapping;

import com.henriqueneil.world.entity.CountryEntity;
import com.henriqueneil.world.model.Country;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Map;

@Mapper(componentModel = "spring", uses = {StateMapper.class, LanguageMapper.class})
public interface CountryMapper {
    Country fromEntity(CountryEntity entity);

    CountryEntity toEntity(Country country);

    @Mapping(target = "states", ignore = true)
    @Mapping(target = "languages", ignore = true)
    CountryEntity fromParameters(Map<String, String> parameters);
}
