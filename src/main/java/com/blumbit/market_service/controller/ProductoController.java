package com.blumbit.market_service.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blumbit.market_service.common.dto.PageableRequest;
import com.blumbit.market_service.common.dto.PageableResponse;
import com.blumbit.market_service.dto.productos.ProductoFilterCriteria;
import com.blumbit.market_service.dto.productos.ProductoResponse;
import com.blumbit.market_service.service.spec.IProductoService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final IProductoService productoService;

    @GetMapping("/paginacion")
    public ResponseEntity<PageableResponse<ProductoResponse>> getProductosPaginacion(
        @RequestParam(defaultValue = "10") Integer pageSize,
        @RequestParam(defaultValue = "1") Integer pageNumber,
        @RequestParam(defaultValue = "id") String sortField,
        @RequestParam(defaultValue = "asc") String sortOrder,
        @RequestParam(required = false) String filterValue,
        @RequestParam(required = false) String nombre,
        @RequestParam(required = false) String descripcion,
        @RequestParam(required = false) String codigoBarra,
        @RequestParam(required = false) String marca,
        @RequestParam(required = false) String nombreCategoria
    ) {

        ProductoFilterCriteria criteria = ProductoFilterCriteria.builder()
            .nombre(nombre)
            .descripcion(descripcion)
            .codigoBarra(codigoBarra)
            .marca(marca)
            .nombreCategoria(nombreCategoria)
            .build();
        PageableRequest<ProductoFilterCriteria> request = PageableRequest.<ProductoFilterCriteria>builder()
            .pageNumber(pageNumber)
            .pageSize(pageSize)
            .sortField(sortField)
            .sortOrder(sortOrder)
            .criterials(criteria)
            .filterValue(filterValue)
            .build();
        return ResponseEntity.ok(productoService.getProductosPagination(request));
    }
    
}
