package com.blumbit.market_service.dto.almacenes;

public record AlmacenResponseDto(
    Integer id,
    String nombre,
    String codigo,
    String descripcion,
    Integer sucursalId,
    String sucursalNombre
) {
}
