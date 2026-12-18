package com.blumbit.market_service.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

import com.blumbit.market_service.dto.sucursales.SucursalRequestDto;
import com.blumbit.market_service.dto.sucursales.SucursalResponseDto;
import com.blumbit.market_service.entities.Sucursal;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SucursalMapper {

    SucursalResponseDto toResponseDto(Sucursal sucursal);

    List<SucursalResponseDto> toResponseDtoList(List<Sucursal> sucursales);

    @Mapping(target = "id", ignore = true)
    Sucursal toEntity(SucursalRequestDto dto);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(SucursalRequestDto dto, @MappingTarget Sucursal sucursal);
}
