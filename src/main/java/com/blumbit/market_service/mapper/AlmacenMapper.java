package com.blumbit.market_service.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

import com.blumbit.market_service.dto.almacenes.AlmacenRequestDto;
import com.blumbit.market_service.dto.almacenes.AlmacenResponseDto;
import com.blumbit.market_service.entities.Almacen;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AlmacenMapper {

    @Mapping(source = "sucursal.id", target = "sucursalId")
    @Mapping(source = "sucursal.nombre", target = "sucursalNombre")
    AlmacenResponseDto toResponseDto(Almacen almacen);

    List<AlmacenResponseDto> toResponseDtoList(List<Almacen> almacenes);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "sucursal", ignore = true)
    Almacen toEntity(AlmacenRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "sucursal", ignore = true)
    void updateEntityFromDto(AlmacenRequestDto dto, @MappingTarget Almacen almacen);
}
