package com.blumbit.market_service.dto.usuarios;

import java.util.List;

public record UsuarioRequestDto(
    String nombre,
    String correo,
    String password,
    List<Integer> rolesIds
) {

}
