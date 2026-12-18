package com.blumbit.market_service.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

import com.blumbit.market_service.dto.clientes.ClienteRequestDto;
import com.blumbit.market_service.dto.clientes.ClienteResponseDto;
import com.blumbit.market_service.entities.Cliente;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ClienteMapper {

    ClienteResponseDto toResponseDto(Cliente cliente);

    List<ClienteResponseDto> toResponseDtoList(List<Cliente> clientes);

    @Mapping(target = "id", ignore = true)
    Cliente toEntity(ClienteRequestDto dto);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(ClienteRequestDto dto, @MappingTarget Cliente cliente);
}
