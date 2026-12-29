package com.mftplus.communication.mapper;

import com.mftplus.communication.model.BaseEntity;

import java.util.List;

public interface BaseMapper<E extends BaseEntity, Req, Res> {

    E toEntity(Req request);

    Res toDto(E entity);

    List<E> toEntityList(List<Req> requestList);

    List<Res> toResponseList(List<E> entityList);
}