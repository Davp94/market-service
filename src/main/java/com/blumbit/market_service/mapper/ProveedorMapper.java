package com.blumbit.market_service.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

import com.blumbit.market_service.dto.proveedores.ProveedorRequestDto;
import com.blumbit.market_service.dto.proveedores.ProveedorResponseDto;
import com.blumbit.market_service.entities.Proveedor;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProveedorMapper {

    ProveedorResponseDto toResponseDto(Proveedor proveedor);

    List<ProveedorResponseDto> toResponseDtoList(List<Proveedor> proveedores);

    @Mapping(target = "id", ignore = true)
    Proveedor toEntity(ProveedorRequestDto dto);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(ProveedorRequestDto dto, @MappingTarget Proveedor proveedor);
}
