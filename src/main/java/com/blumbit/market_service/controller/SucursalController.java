package com.blumbit.market_service.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.blumbit.market_service.dto.sucursales.SucursalRequestDto;
import com.blumbit.market_service.dto.sucursales.SucursalResponseDto;
import com.blumbit.market_service.service.spec.ISucursalService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/sucursales")
@RequiredArgsConstructor
public class SucursalController {

    private final ISucursalService sucursalService;

    @GetMapping
    public ResponseEntity<List<SucursalResponseDto>> getAllSucursales() {
        return ResponseEntity.ok(sucursalService.getAllSucursales());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SucursalResponseDto> getSucursalById(@PathVariable Integer id) {
        return ResponseEntity.ok(sucursalService.getSucursalById(id));
    }

    @PostMapping
    public ResponseEntity<SucursalResponseDto> createSucursal(
            @RequestBody @Valid SucursalRequestDto dto) {
        SucursalResponseDto created = sucursalService.createSucursal(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SucursalResponseDto> updateSucursal(
            @PathVariable Integer id,
            @RequestBody @Valid SucursalRequestDto dto) {
        return ResponseEntity.ok(sucursalService.updateSucursal(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSucursal(@PathVariable Integer id) {
        sucursalService.deleteSucursal(id);
        return ResponseEntity.noContent().build();
    }
}
