package com.blumbit.market_service.dto.compras;

import java.math.BigDecimal;

public record DetalleCompraRequest(
    Integer cantidad,
    BigDecimal precioUnitarioCompra,
    String observaciones,
    Integer productoId,
    Integer almacenId
) {
}
