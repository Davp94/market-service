package com.blumbit.market_service.dto.productos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductoRequest {
    private String nombre;
    private String codigoBarra;
    private String unidadMedida;
    private String marca;
    private String descripcion;
    private String precioVentaActual;
    private String imagen;
    private Integer stockMinimo;
    private Integer categoriaId;
}
