package com.blumbit.market_service.dto.proveedores;

public record ProveedorResponseDto(
    Integer id,
    String razonSocial,
    String nroIdentificacion,
    String contacto,
    String telefono,
    String correo,
    String observaciones,
    Boolean estado
) {
}
