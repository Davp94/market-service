package com.blumbit.market_service.service.spec;

import java.util.List;

import com.blumbit.market_service.dto.proveedores.ProveedorRequestDto;
import com.blumbit.market_service.dto.proveedores.ProveedorResponseDto;

public interface IProveedorService {

    List<ProveedorResponseDto> getAllProveedores();

    ProveedorResponseDto getProveedorById(Integer id);

    ProveedorResponseDto createProveedor(ProveedorRequestDto dto);

    ProveedorResponseDto updateProveedor(Integer id, ProveedorRequestDto dto);

    void deleteProveedor(Integer id);
}
