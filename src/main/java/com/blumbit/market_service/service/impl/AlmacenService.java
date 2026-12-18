package com.blumbit.market_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.blumbit.market_service.dto.almacenes.AlmacenRequestDto;
import com.blumbit.market_service.dto.almacenes.AlmacenResponseDto;
import com.blumbit.market_service.entities.Almacen;
import com.blumbit.market_service.entities.Sucursal;
import com.blumbit.market_service.exception.ResourceNotFoundException;
import com.blumbit.market_service.mapper.AlmacenMapper;
import com.blumbit.market_service.repository.AlmacenRepository;
import com.blumbit.market_service.repository.SucursalRepository;
import com.blumbit.market_service.service.spec.IAlmacenService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AlmacenService implements IAlmacenService {

    private final AlmacenRepository almacenRepository;
    private final SucursalRepository sucursalRepository;
    private final AlmacenMapper almacenMapper;

    @Override
    public List<AlmacenResponseDto> getAllAlmacenes() {
        return almacenMapper.toResponseDtoList(almacenRepository.findAll());
    }

    @Override
    public AlmacenResponseDto getAlmacenById(Integer id) {
        return almacenMapper.toResponseDto(findAlmacen(id));
    }

    @Override
    @Transactional
    public AlmacenResponseDto createAlmacen(AlmacenRequestDto dto) {
        Almacen almacen = almacenMapper.toEntity(dto);
        almacen.setSucursal(findSucursal(dto.sucursalId()));
        return almacenMapper.toResponseDto(almacenRepository.save(almacen));
    }

    @Override
    @Transactional
    public AlmacenResponseDto updateAlmacen(Integer id, AlmacenRequestDto dto) {
        Almacen almacen = findAlmacen(id);
        almacenMapper.updateEntityFromDto(dto, almacen);
        almacen.setSucursal(findSucursal(dto.sucursalId()));
        return almacenMapper.toResponseDto(almacenRepository.save(almacen));
    }

    @Override
    @Transactional
    public void deleteAlmacen(Integer id) {
        almacenRepository.delete(findAlmacen(id));
    }

    private Almacen findAlmacen(Integer id) {
        return almacenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Almacen", id));
    }

    private Sucursal findSucursal(Integer sucursalId) {
        return sucursalRepository.findById(sucursalId)
                .orElseThrow(() -> new ResourceNotFoundException("Sucursal", sucursalId));
    }
}
