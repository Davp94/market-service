package com.blumbit.market_service.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.blumbit.market_service.dto.usuarios.UsuarioRequestDto;
import com.blumbit.market_service.dto.usuarios.UsuarioResponseDto;
import com.blumbit.market_service.entities.Usuario;

@Mapper 
public interface UsuarioMapper {

    @Mapping(source = "nombre", target = "username")
    UsuarioResponseDto toResponseDto(Usuario usuario);

    List<UsuarioResponseDto> toResponseDtoList(List<Usuario> usuarios);

    @Mapping(target = "id", ignore = true)
    Usuario toEntity(UsuarioRequestDto dto);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromDto(UsuarioRequestDto dto, @MappingTarget Usuario usuario);
}
