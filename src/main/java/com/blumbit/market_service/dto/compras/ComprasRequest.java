package com.blumbit.market_service.dto.compras;

import java.math.BigDecimal;
import java.util.List;

public record ComprasRequest(
    Integer proveedorId,
    Integer usuarioId,
    BigDecimal descuentoTotal,
    String detalle,
    List<DetalleCompraRequest> detalleCompra
) {

}
