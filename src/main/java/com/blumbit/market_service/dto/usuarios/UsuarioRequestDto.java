package com.blumbit.market_service.dto.usuarios;

public record UsuarioRequestDto(
    String nombre,
    String correo,
    String password
) {

}
