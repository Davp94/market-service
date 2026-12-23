package com.blumbit.market_service.dto.compras;

import java.math.BigDecimal;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record ComprasRequest(
    @NotNull(message = "El proveedor es obligatorio") Integer proveedorId,
    @NotNull(message = "El usuario es obligatorio") Integer usuarioId,
    @DecimalMin(value = "0.0", message = "El descuento total no puede ser negativo") BigDecimal descuentoTotal,
    String detalle,
    @NotEmpty(message = "La compra debe tener al menos un detalle") @Valid List<DetalleCompraRequest> detalleCompra
) {

}
