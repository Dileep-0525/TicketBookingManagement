package com.dileep.tb.base;

import org.mapstruct.MappingTarget;

public interface BaseMapper<E, D> {

    D toDto(E entity);

    E toEntity(D dto);

    void updateEntity(D dto, @MappingTarget E entity);
}
