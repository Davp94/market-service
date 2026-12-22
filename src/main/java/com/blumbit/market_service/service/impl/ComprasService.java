package com.blumbit.market_service.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.blumbit.market_service.dto.compras.AnularCompraDto;
import com.blumbit.market_service.dto.compras.CompraResponse;
import com.blumbit.market_service.entities.Compra;
import com.blumbit.market_service.entities.DetalleCompra;
import com.blumbit.market_service.exception.ResourceNotFoundException;
import com.blumbit.market_service.mapper.CompraMapper;
import com.blumbit.market_service.repository.AlmacenProductoRepository;
import com.blumbit.market_service.repository.AlmacenRepository;
import com.blumbit.market_service.repository.CompraRepository;
import com.blumbit.market_service.repository.DetalleCompraRepository;
import com.blumbit.market_service.repository.ProductoRepository;
import com.blumbit.market_service.repository.ProveedorRepository;
import com.blumbit.market_service.repository.UsuarioRepository;
import com.blumbit.market_service.service.spec.IComprasService;
import com.blumbit.market_service.service.spec.IPdfService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ComprasService implements IComprasService{

    private final FileService fileService;
    private final IPdfService pdfService;
    private final CompraRepository compraRepository;
    private final ProveedorRepository proveedorRepository;
    private final UsuarioRepository usuarioRepository;
    private final DetalleCompraRepository detalleCompraRepository;
    private final AlmacenRepository almacenRepository;
    private final ProductoRepository productoRepository;
    private final AlmacenProductoRepository almacenProductoRepository;
    private final CompraMapper compraMapper;

    ComprasService(FileService fileService) {
        this.fileService = fileService;
    }

    @Override
    public List<CompraResponse> findAllCompras() {
        return compraRepository.findAll().stream()
        .map(compraMapper::toResponseDto)
        .collect(Collectors.toList());
    }

    @Override
    public CompraResponse findCompraById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findCompraById'");
    }

    @Override
    public CompraResponse createCompra(CompraResponse compraResponse) {
        //validate data
        //create compra -> compraId
        //create detalleCompra -- valid Inventario
        
        throw new UnsupportedOperationException("Unimplemented method 'createCompra'");
    }

    @Override
    public void anularCompra(Integer id, AnularCompraDto anularCompraDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'anularCompra'");
    }

    @Override
    public byte[] generateReport(Integer id) {
        Compra compraRetrieved = compraRepository.findById(id)
        .orElseThrow(()-> new ResourceNotFoundException("Compra", id));

        List<DetalleCompra> detalle = detalleCompraRepository.findByCompraId(id);
        Map<String, Object> compraReportData = new HashMap<>();
        compraReportData.put("compra", compraRetrieved);
        compraReportData.put("detalleCompra", detalle);
        compraReportData.put("total", detalle.stream().map(d->d.getPrecioUnitarioCompra()
        .multiply(BigDecimal.valueOf(d.getCantidad()))).reduce(BigDecimal.ZERO, BigDecimal::add));

        return pdfService.generatePdfReport("compras-report", compraReportData);

    }

}
