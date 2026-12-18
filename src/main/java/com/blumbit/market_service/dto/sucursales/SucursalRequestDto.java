package com.blumbit.market_service.dto.sucursales;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SucursalRequestDto(
    @NotBlank @Size(max = 100) String nombre,
    @NotBlank @Size(max = 255) String direccion,
    @NotBlank @Size(max = 20) String telefono,
    @NotBlank @Size(max = 100) String ciudad
) {
}
