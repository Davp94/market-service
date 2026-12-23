package com.blumbit.market_service.service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.blumbit.market_service.dto.compras.AnularCompraDto;
import com.blumbit.market_service.dto.compras.CompraResponse;
import com.blumbit.market_service.dto.compras.ComprasRequest;
import com.blumbit.market_service.dto.compras.DetalleCompraRequest;
import com.blumbit.market_service.entities.Almacen;
import com.blumbit.market_service.entities.AlmacenProducto;
import com.blumbit.market_service.entities.Compra;
import com.blumbit.market_service.entities.DetalleCompra;
import com.blumbit.market_service.entities.Producto;
import com.blumbit.market_service.entities.Proveedor;
import com.blumbit.market_service.entities.Usuario;
import com.blumbit.market_service.exception.ResourceNotFoundException;
import com.blumbit.market_service.mapper.CompraMapper;
import com.blumbit.market_service.mapper.DetalleCompraMapper;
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
public class ComprasService implements IComprasService {

    private static final String ESTADO_REGISTRADA = "REGISTRADA";
    private static final String ESTADO_ANULADA = "ANULADA";
    private static final DateTimeFormatter CODIGO_FECHA_FORMAT = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    private final IPdfService pdfService;
    private final CompraRepository compraRepository;
    private final ProveedorRepository proveedorRepository;
    private final UsuarioRepository usuarioRepository;
    private final DetalleCompraRepository detalleCompraRepository;
    private final AlmacenRepository almacenRepository;
    private final ProductoRepository productoRepository;
    private final AlmacenProductoRepository almacenProductoRepository;
    private final CompraMapper compraMapper;
    private final DetalleCompraMapper detalleCompraMapper;

    @Override
    @Transactional(readOnly = true)
    public List<CompraResponse> findAllCompras() {
        return compraRepository.findAll().stream()
                .map(compra -> compraMapper.toResponseDto(
                        compra,
                        detalleCompraRepository.findByCompraId(compra.getId())))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CompraResponse findCompraById(Integer id) {
        Compra compra = findCompra(id);
        List<DetalleCompra> detalles = detalleCompraRepository.findByCompraId(id);
        return compraMapper.toResponseDto(compra, detalles);
    }

    @Override
    @Transactional
    public CompraResponse createCompra(ComprasRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Los datos de la compra son obligatorios");
        }
        if (request.proveedorId() == null) {
            throw new IllegalArgumentException("El proveedor es obligatorio");
        }
        if (request.usuarioId() == null) {
            throw new IllegalArgumentException("El usuario es obligatorio");
        }
        if (request.detalleCompra() == null || request.detalleCompra().isEmpty()) {
            throw new IllegalArgumentException("La compra debe tener al menos un detalle");
        }
        if (request.descuentoTotal() != null && request.descuentoTotal().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El descuento total no puede ser negativo");
        }

        Proveedor proveedor = proveedorRepository.findById(request.proveedorId())
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor", request.proveedorId()));
        Usuario usuario = usuarioRepository.findById(request.usuarioId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario", request.usuarioId()));

        Compra compra = compraMapper.toEntity(request);
        compra.setProveedor(proveedor);
        compra.setUsuario(usuario);
        compra.setCodigo(generateCodigo());
        compra.setFecha(LocalDateTime.now());
        compra.setEstado(ESTADO_REGISTRADA);
        if (compra.getDescuentoTotal() == null) {
            compra.setDescuentoTotal(BigDecimal.ZERO);
        }

        Compra savedCompra = compraRepository.save(compra);
        List<DetalleCompra> savedDetalles = new ArrayList<>();

        for (DetalleCompraRequest detalleRequest : request.detalleCompra()) {
            validateDetalle(detalleRequest);

            Producto producto = productoRepository.findById(detalleRequest.productoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto", detalleRequest.productoId()));
            Almacen almacen = almacenRepository.findById(detalleRequest.almacenId())
                    .orElseThrow(() -> new ResourceNotFoundException("Almacen", detalleRequest.almacenId()));

            DetalleCompra detalle = detalleCompraMapper.toEntity(detalleRequest);
            detalle.setCompra(savedCompra);
            detalle.setProducto(producto);
            detalle.setAlmacen(almacen);

            savedDetalles.add(detalleCompraRepository.save(detalle));
            aumentarInventario(almacen, producto, detalleRequest.cantidad());
        }

        return compraMapper.toResponseDto(savedCompra, savedDetalles);
    }

    @Override
    @Transactional
    public void anularCompra(Integer id, AnularCompraDto anularCompraDto) {
        Compra compra = findCompra(id);

        if (ESTADO_ANULADA.equalsIgnoreCase(compra.getEstado())) {
            throw new IllegalArgumentException("La compra ya fue anulada");
        }

        List<DetalleCompra> detalles = detalleCompraRepository.findByCompraId(id);
        for (DetalleCompra detalle : detalles) {
            disminuirInventario(detalle);
        }

        if (anularCompraDto != null && anularCompraDto.getDetalle() != null
                && !anularCompraDto.getDetalle().isBlank()) {
            String observacionesActuales = compra.getObservaciones();
            compra.setObservaciones(observacionesActuales == null || observacionesActuales.isBlank()
                    ? anularCompraDto.getDetalle()
                    : observacionesActuales + System.lineSeparator() + anularCompraDto.getDetalle());
        }

        compra.setEstado(ESTADO_ANULADA);
        compraRepository.save(compra);
    }

    @Override
    @Transactional(readOnly = true)
    public byte[] generateReport(Integer id) {
        Compra compraRetrieved = findCompra(id);

        List<DetalleCompra> detalle = detalleCompraRepository.findByCompraId(id);
        Map<String, Object> compraReportData = new HashMap<>();
        compraReportData.put("compra", compraRetrieved);
        compraReportData.put("detalleCompra", detalle);
        compraReportData.put("total", detalle.stream()
                .map(d -> d.getPrecioUnitarioCompra().multiply(BigDecimal.valueOf(d.getCantidad())))
                .reduce(BigDecimal.ZERO, BigDecimal::add));

        return pdfService.generatePdfReport("compras-report", compraReportData);
    }

    private Compra findCompra(Integer id) {
        return compraRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Compra", id));
    }

    private void validateDetalle(DetalleCompraRequest detalle) {
        if (detalle == null) {
            throw new IllegalArgumentException("El detalle de compra no puede ser nulo");
        }
        if (detalle.cantidad() == null || detalle.cantidad() <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        if (detalle.precioUnitarioCompra() == null
                || detalle.precioUnitarioCompra().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio unitario de compra no puede ser negativo");
        }
        if (detalle.productoId() == null) {
            throw new IllegalArgumentException("El producto es obligatorio");
        }
        if (detalle.almacenId() == null) {
            throw new IllegalArgumentException("El almacen es obligatorio");
        }
    }

    private void aumentarInventario(Almacen almacen, Producto producto, Integer cantidad) {
        AlmacenProducto inventario = almacenProductoRepository
                .findByAlmacenIdAndProductoId(almacen.getId(), producto.getId())
                .orElseGet(() -> {
                    AlmacenProducto nuevo = new AlmacenProducto();
                    nuevo.setAlmacen(almacen);
                    nuevo.setProducto(producto);
                    nuevo.setCantidadActual(0);
                    return nuevo;
                });

        int cantidadActual = inventario.getCantidadActual() == null ? 0 : inventario.getCantidadActual();
        inventario.setCantidadActual(cantidadActual + cantidad);
        inventario.setFechaActualizacion(LocalDate.now());
        almacenProductoRepository.save(inventario);
    }

    private void disminuirInventario(DetalleCompra detalle) {
        Integer almacenId = detalle.getAlmacen().getId();
        Integer productoId = detalle.getProducto().getId();

        AlmacenProducto inventario = almacenProductoRepository
                .findByAlmacenIdAndProductoId(almacenId, productoId)
                .orElse(null);
        if (inventario == null) {
            return;
        }

        int cantidadActual = inventario.getCantidadActual() == null ? 0 : inventario.getCantidadActual();
        int nuevaCantidad = cantidadActual - detalle.getCantidad();
        if (nuevaCantidad < 0) {
            throw new IllegalArgumentException(
                    "No hay stock suficiente en almacen para anular la compra del producto " + productoId);
        }

        inventario.setCantidadActual(nuevaCantidad);
        inventario.setFechaActualizacion(LocalDate.now());
        almacenProductoRepository.save(inventario);
    }

    private String generateCodigo() {
        String codigo;
        do {
            codigo = "COMP-" + LocalDateTime.now().format(CODIGO_FECHA_FORMAT) + "-"
                    + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        } while (compraRepository.existsByCodigo(codigo));
        return codigo;
    }
}
