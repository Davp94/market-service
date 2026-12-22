package com.blumbit.market_service.dto.compras;

import java.math.BigDecimal;

public record DetalleCompraResponse(
    Integer id,
    Integer compraId,
    Integer productoId,
    Integer almacenId,
    Integer cantidad,
    BigDecimal precioUnitarioCompra,
    String observaciones
) {

}
