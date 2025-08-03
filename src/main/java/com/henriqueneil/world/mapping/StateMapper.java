package com.henriqueneil.world.mapping;

import com.henriqueneil.world.entity.StateEntity;
import com.henriqueneil.world.model.State;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StateMapper {

    @Mapping(source = "id.code", target = "code")
    @Mapping(source = "id.stateCode", target = "stateCode")
    State fromEntity(StateEntity entity);

    @Mapping(source = "code", target = "id.code")
    @Mapping(source = "stateCode", target = "id.stateCode")
    StateEntity toEntity(State state);

    @Mapping(source = "code", target = "id.code")
    @Mapping(source = "stateCode", target = "id.stateCode")
    StateEntity toEntity(State state, @MappingTarget StateEntity entity);
}
