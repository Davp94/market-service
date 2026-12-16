package com.blumbit.market_service.dto.productos;

import com.blumbit.market_service.entities.Producto;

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
public class ProductoResponse {
    private Integer id;
    private String nombre;
    private String codigoBarra;
    private String unidadMedida;
    private String marca;
    private String descripcion;
    private String precioVentaActual;
    private String imagen;
    private Boolean estado;
    private Integer stockMinimo;
    private String fechaRegistro;

    public static ProductoResponse fromEntity(Producto producto) {
        return ProductoResponse.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .codigoBarra(producto.getCodigoBarra())
                .unidadMedida(producto.getUnidadMedida())
                .marca(producto.getMarca())
                .descripcion(producto.getDescripcion())
                .precioVentaActual(producto.getPrecioVentaActual() == null
                        ? null
                        : producto.getPrecioVentaActual().toString())
                .imagen(producto.getImagen())
                .estado(producto.isEstado())
                .stockMinimo(producto.getStockMinimo())
                .fechaRegistro(producto.getFechaRegistro() == null
                        ? null
                        : producto.getFechaRegistro().toString())
                .build();
    }
}
