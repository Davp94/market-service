package com.blumbit.market_service.dto.proveedores;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProveedorRequestDto(
    @NotBlank @Size(max = 255) String razonSocial,
    @Size(max = 30) String nroIdentificacion,
    @NotBlank @Size(max = 100) String contacto,
    @NotBlank @Size(max = 20) String telefono,
    @Email @Size(max = 150) String correo,
    String observaciones,
    Boolean estado
) {
}
