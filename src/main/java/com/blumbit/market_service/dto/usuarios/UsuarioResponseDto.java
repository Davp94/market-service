package com.blumbit.market_service.dto.usuarios;

import java.util.List;

import com.blumbit.market_service.dto.roles.RolResponseDto;

public record UsuarioResponseDto(
    Integer id,
    String username,
    String correo,
    List<RolResponseDto> roles,
    List<Integer> sucursalesIds
) {

}
