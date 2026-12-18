package com.blumbit.market_service.dto.sucursales;

public record SucursalResponseDto(
    Integer id,
    String nombre,
    String direccion,
    String telefono,
    String ciudad
) {
}
