package com.blumbit.market_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blumbit.market_service.dto.sucursales.SucursalRequestDto;
import com.blumbit.market_service.dto.sucursales.SucursalResponseDto;
import com.blumbit.market_service.entities.Sucursal;
import com.blumbit.market_service.exception.ResourceNotFoundException;
import com.blumbit.market_service.mapper.SucursalMapper;
import com.blumbit.market_service.repository.SucursalRepository;
import com.blumbit.market_service.service.spec.ISucursalService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SucursalService implements ISucursalService {

    private final SucursalRepository sucursalRepository;
    private final SucursalMapper sucursalMapper;

    @Override
    public List<SucursalResponseDto> getAllSucursales() {
        return sucursalMapper.toResponseDtoList(sucursalRepository.findAll());
    }

    @Override
    public SucursalResponseDto getSucursalById(Integer id) {
        return sucursalMapper.toResponseDto(findSucursal(id));
    }

    @Override
    public SucursalResponseDto createSucursal(SucursalRequestDto dto) {
        Sucursal sucursal = sucursalRepository.save(sucursalMapper.toEntity(dto));
        return sucursalMapper.toResponseDto(sucursal);
    }

    @Override
    public SucursalResponseDto updateSucursal(Integer id, SucursalRequestDto dto) {
        Sucursal sucursal = findSucursal(id);
        sucursalMapper.updateEntityFromDto(dto, sucursal);
        return sucursalMapper.toResponseDto(sucursalRepository.save(sucursal));
    }

    @Override
    public void deleteSucursal(Integer id) {
        sucursalRepository.delete(findSucursal(id));
    }

    private Sucursal findSucursal(Integer id) {
        return sucursalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sucursal", id));
    }
}
