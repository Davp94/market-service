package com.blumbit.market_service.service.spec;

import java.util.List;

import com.blumbit.market_service.dto.almacenes.AlmacenRequestDto;
import com.blumbit.market_service.dto.almacenes.AlmacenResponseDto;

public interface IAlmacenService {

    List<AlmacenResponseDto> getAllAlmacenes();

    AlmacenResponseDto getAlmacenById(Integer id);

    AlmacenResponseDto createAlmacen(AlmacenRequestDto dto);

    AlmacenResponseDto updateAlmacen(Integer id, AlmacenRequestDto dto);

    void deleteAlmacen(Integer id);
}
