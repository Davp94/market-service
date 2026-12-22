package com.blumbit.market_service.dto.compras;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record CompraResponse(
    Integer id,
    String codigo,
    LocalDateTime fecha,
    Integer proveedorId,
    String proveedorRazonSocial,
    Integer usuarioId,
    BigDecimal descuentTotal,
    String estado,
    String detalle,
    List<DetalleCompraResponse> detalleCompra
) {

}
