package com.blumbit.market_service.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blumbit.market_service.common.dto.PageableResponse;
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
    public ResponseEntity<PageableResponse<ProductoResponse>> getProductosPaginacion() {
        return ResponseEntity.ok(null);
    }
    
}
