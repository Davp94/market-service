package com.blumbit.market_service.service.spec;

import java.util.List;

import com.blumbit.market_service.dto.sucursales.SucursalRequestDto;
import com.blumbit.market_service.dto.sucursales.SucursalResponseDto;

public interface ISucursalService {

    List<SucursalResponseDto> getAllSucursales();

    SucursalResponseDto getSucursalById(Integer id);

    SucursalResponseDto createSucursal(SucursalRequestDto dto);

    SucursalResponseDto updateSucursal(Integer id, SucursalRequestDto dto);

    void deleteSucursal(Integer id);
}
