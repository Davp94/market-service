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
public class ProductoFilterCriteria {
    private String nombre;
    private String descripcion;
    private String codigoBarra;
    private String marca;
    private String nombreCategoria;
    private Integer almacenId;
}
