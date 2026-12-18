package com.blumbit.market_service.dto.clientes;

import java.time.LocalDate;

public record ClienteResponseDto(
    Integer id,
    String nombreCompleto,
    String nroIdentificacion,
    LocalDate fechaNacimiento,
    String telefono,
    String correo,
    Boolean estado
) {
}
