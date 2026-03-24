package com.peoplepro.authservice.Mapper;

import java.util.List;

public interface BaseMapper<E, D> {

    D toDto(E entity);

    E toEntity(D dataModel);

    List<D> toDtoList(List<E> entity);

    List<E> toEntityList(List<D> dataModel);

}
