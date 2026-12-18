package com.blumbit.market_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blumbit.market_service.dto.proveedores.ProveedorRequestDto;
import com.blumbit.market_service.dto.proveedores.ProveedorResponseDto;
import com.blumbit.market_service.entities.Proveedor;
import com.blumbit.market_service.exception.ResourceNotFoundException;
import com.blumbit.market_service.mapper.ProveedorMapper;
import com.blumbit.market_service.repository.ProveedorRepository;
import com.blumbit.market_service.service.spec.IProveedorService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProveedorService implements IProveedorService {

    private final ProveedorRepository proveedorRepository;
    private final ProveedorMapper proveedorMapper;

    @Override
    public List<ProveedorResponseDto> getAllProveedores() {
        return proveedorMapper.toResponseDtoList(proveedorRepository.findAll());
    }

    @Override
    public ProveedorResponseDto getProveedorById(Integer id) {
        return proveedorMapper.toResponseDto(findProveedor(id));
    }

    @Override
    public ProveedorResponseDto createProveedor(ProveedorRequestDto dto) {
        Proveedor proveedor = proveedorMapper.toEntity(dto);
        if (proveedor.getEstado() == null) {
            proveedor.setEstado(true);
        }
        return proveedorMapper.toResponseDto(proveedorRepository.save(proveedor));
    }

    @Override
    public ProveedorResponseDto updateProveedor(Integer id, ProveedorRequestDto dto) {
        Proveedor proveedor = findProveedor(id);
        proveedorMapper.updateEntityFromDto(dto, proveedor);
        return proveedorMapper.toResponseDto(proveedorRepository.save(proveedor));
    }

    @Override
    public void deleteProveedor(Integer id) {
        proveedorRepository.delete(findProveedor(id));
    }

    private Proveedor findProveedor(Integer id) {
        return proveedorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor", id));
    }
}
