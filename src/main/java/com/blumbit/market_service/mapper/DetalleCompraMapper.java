package com.blumbit.market_service.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.blumbit.market_service.dto.compras.DetalleCompraRequest;
import com.blumbit.market_service.dto.compras.DetalleCompraResponse;
import com.blumbit.market_service.entities.Almacen;
import com.blumbit.market_service.entities.DetalleCompra;
import com.blumbit.market_service.entities.Producto;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface DetalleCompraMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "compra", ignore = true)
    @Mapping(source = "productoId", target = "producto")
    @Mapping(source = "almacenId", target = "almacen")
    DetalleCompra toEntity(DetalleCompraRequest request);

    @Mapping(source = "compra.id", target = "compraId")
    @Mapping(source = "producto.id", target = "productoId")
    @Mapping(source = "almacen.id", target = "almacenId")
    DetalleCompraResponse toResponseDto(DetalleCompra detalleCompra);

    List<DetalleCompraResponse> toResponseDtoList(List<DetalleCompra> detallesCompra);

    default Producto mapProductoId(Integer id) {
        if (id == null) {
            return null;
        }
        Producto producto = new Producto();
        producto.setId(id);
        return producto;
    }

    default Almacen mapAlmacenId(Integer id) {
        if (id == null) {
            return null;
        }
        Almacen almacen = new Almacen();
        almacen.setId(id);
        return almacen;
    }
}
