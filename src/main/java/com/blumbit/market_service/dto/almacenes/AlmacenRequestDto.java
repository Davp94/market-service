package com.blumbit.market_service.dto.almacenes;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AlmacenRequestDto(
    @NotBlank @Size(max = 100) String nombre,
    @Size(max = 100) String codigo,
    String descripcion,
    @NotNull Integer sucursalId
) {
}
