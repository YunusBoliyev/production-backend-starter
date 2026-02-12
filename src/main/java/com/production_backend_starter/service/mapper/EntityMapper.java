package com.production_backend_starter.service.mapper;

import java.util.Collection;

public interface EntityMapper<E, D> {

    D map2DTO(E entity);

    E map2Entity(D dto);

    Collection<D> map2DTOs(Collection<E> entities);

    Collection<E> map2Entities(Collection<D> dtos);
}
