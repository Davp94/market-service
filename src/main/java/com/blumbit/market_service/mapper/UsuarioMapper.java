package com.blumbit.market_service.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

import com.blumbit.market_service.dto.usuarios.UsuarioRequestDto;
import com.blumbit.market_service.dto.usuarios.UsuarioResponseDto;
import com.blumbit.market_service.entities.Usuario;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING) 
public interface UsuarioMapper {

    @Mapping(source = "nombre", target = "username")
    @Mapping(source = "rolesUsuario", target = "roles")
    @Mapping(target = "sucursalesIds", expression = "java(usuario.getSucursalesUsuario() == null ? java.util.List.of() : usuario.getSucursalesUsuario().stream().map(su -> su.getSucursal().getId()).toList())")
    UsuarioResponseDto toResponseDto(Usuario usuario);

    List<UsuarioResponseDto> toResponseDtoList(List<Usuario> usuarios);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "rolesUsuario", ignore = true)
    @Mapping(target = "sucursalesUsuario", ignore = true)
    Usuario toEntity(UsuarioRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "rolesUsuario", ignore = true)
    @Mapping(target = "sucursalesUsuario", ignore = true)
    void updateEntityFromDto(UsuarioRequestDto dto, @MappingTarget Usuario usuario);
}
