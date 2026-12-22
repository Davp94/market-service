package com.blumbit.market_service.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.blumbit.market_service.dto.compras.CompraResponse;
import com.blumbit.market_service.dto.compras.ComprasRequest;
import com.blumbit.market_service.entities.Compra;
import com.blumbit.market_service.entities.DetalleCompra;
import com.blumbit.market_service.entities.Proveedor;
import com.blumbit.market_service.entities.Usuario;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    uses = DetalleCompraMapper.class
)
public interface CompraMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "codigo", ignore = true)
    @Mapping(target = "fecha", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "observaciones", ignore = true)
    @Mapping(source = "proveedorId", target = "proveedor")
    @Mapping(source = "usuarioId", target = "usuario")
    Compra toEntity(ComprasRequest request);

    @Mapping(source = "compra.proveedor.id", target = "proveedorId")
    @Mapping(source = "compra.proveedor.razonSocial", target = "proveedorRazonSocial")
    @Mapping(source = "compra.usuario.id", target = "usuarioId")
    @Mapping(source = "compra.descuentoTotal", target = "descuentTotal")
    @Mapping(source = "detalles", target = "detalleCompra")
    CompraResponse toResponseDto(Compra compra, List<DetalleCompra> detalles);

    default Proveedor mapProveedorId(Integer id) {
        if (id == null) {
            return null;
        }
        Proveedor proveedor = new Proveedor();
        proveedor.setId(id);
        return proveedor;
    }

    default Usuario mapUsuarioId(Integer id) {
        if (id == null) {
            return null;
        }
        Usuario usuario = new Usuario();
        usuario.setId(id);
        return usuario;
    }
}
