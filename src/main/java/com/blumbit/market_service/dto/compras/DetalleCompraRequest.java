package com.blumbit.market_service.dto.compras;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record DetalleCompraRequest(
    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser mayor a cero")
    Integer cantidad,
    @NotNull(message = "El precio unitario de compra es obligatorio")
    @DecimalMin(value = "0.0", message = "El precio unitario de compra no puede ser negativo")
    BigDecimal precioUnitarioCompra,
    String observaciones,
    @NotNull(message = "El producto es obligatorio") Integer productoId,
    @NotNull(message = "El almacen es obligatorio") Integer almacenId
) {
}
