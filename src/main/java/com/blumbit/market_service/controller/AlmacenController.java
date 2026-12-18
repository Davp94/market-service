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

import com.blumbit.market_service.dto.almacenes.AlmacenRequestDto;
import com.blumbit.market_service.dto.almacenes.AlmacenResponseDto;
import com.blumbit.market_service.service.spec.IAlmacenService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/almacenes")
@RequiredArgsConstructor
public class AlmacenController {

    private final IAlmacenService almacenService;

    @GetMapping
    public ResponseEntity<List<AlmacenResponseDto>> getAllAlmacenes() {
        return ResponseEntity.ok(almacenService.getAllAlmacenes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlmacenResponseDto> getAlmacenById(@PathVariable Integer id) {
        return ResponseEntity.ok(almacenService.getAlmacenById(id));
    }

    @PostMapping
    public ResponseEntity<AlmacenResponseDto> createAlmacen(
            @RequestBody @Valid AlmacenRequestDto dto) {
        AlmacenResponseDto created = almacenService.createAlmacen(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlmacenResponseDto> updateAlmacen(
            @PathVariable Integer id,
            @RequestBody @Valid AlmacenRequestDto dto) {
        return ResponseEntity.ok(almacenService.updateAlmacen(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAlmacen(@PathVariable Integer id) {
        almacenService.deleteAlmacen(id);
        return ResponseEntity.noContent().build();
    }
}
