package com.blumbit.market_service.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.blumbit.market_service.dto.compras.AnularCompraDto;
import com.blumbit.market_service.dto.compras.CompraResponse;
import com.blumbit.market_service.dto.compras.ComprasRequest;
import com.blumbit.market_service.service.spec.IComprasService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/compras")
@RequiredArgsConstructor
public class ComprasController {

    private final IComprasService comprasService;

    @GetMapping
    public ResponseEntity<List<CompraResponse>> getAllCompras() {
        return ResponseEntity.ok(comprasService.findAllCompras());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompraResponse> getCompraById(@PathVariable Integer id) {
        return ResponseEntity.ok(comprasService.findCompraById(id));
    }

    @PostMapping
    public ResponseEntity<CompraResponse> createCompra(
            @RequestBody @Valid ComprasRequest request) {
        CompraResponse created = comprasService.createCompra(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @RequestMapping(
            value = "/{id}/anular",
            method = { RequestMethod.POST, RequestMethod.PUT, RequestMethod.PATCH })
    public ResponseEntity<Void> anularCompra(
            @PathVariable Integer id,
            @RequestBody @Valid AnularCompraDto anularCompraDto) {
        comprasService.anularCompra(id, anularCompraDto);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = { "/{id}/report", "/{id}/reporte" }, produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> generateReport(@PathVariable Integer id) {
        byte[] report = comprasService.generateReport(id);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .contentLength(report.length)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.inline()
                                .filename("compra-" + id + ".pdf")
                                .build()
                                .toString())
                .body(report);
    }
}
