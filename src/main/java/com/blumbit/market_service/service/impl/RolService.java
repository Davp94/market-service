package com.blumbit.market_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blumbit.market_service.dto.roles.RolRequestDto;
import com.blumbit.market_service.dto.roles.RolResponseDto;
import com.blumbit.market_service.entities.Rol;
import com.blumbit.market_service.repository.RolRepository;
import com.blumbit.market_service.service.spec.IRolService;

@Service 
public class RolService implements IRolService{

    private final RolRepository rolRepository;

    RolService(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public List<RolResponseDto> getAllRoles() {
        return rolRepository.findAll().stream()
                .map(RolResponseDto::fromEntity)
                .toList();
    }

    @Override
    public RolResponseDto getRolById(Integer id) {
        return rolRepository.findById(id).map(RolResponseDto::fromEntity)
                .orElse(null);
    }

    @Override
    public RolResponseDto createRol(RolRequestDto rol) {
        Rol rolToSave = RolRequestDto.toEntity(rol);
        return RolResponseDto.fromEntity(rolRepository.save(rolToSave));
    }

    @Override
    public RolResponseDto updateRol(Integer id, RolRequestDto rol) {
        Rol rolRetrieved = rolRepository.findById(id).orElse(null);
        if(rolRetrieved == null) {
            return null;
        }
        rolRetrieved.setNombres(rol.getNombres());
        rolRetrieved.setDescripcion(rol.getDescripcion());
        rolRepository.save(rolRetrieved);
        return RolResponseDto.fromEntity(rolRepository.save(rolRetrieved));
    }

    @Override
    public void deleteRol(Integer id) {
        rolRepository.deleteById(id);
    }
}
