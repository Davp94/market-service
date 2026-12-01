package com.blumbit.market_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blumbit.market_service.entities.Rol;
import com.blumbit.market_service.repository.RolRepository;

@Service 
public class RolService {

    @Autowired 
    private RolRepository rolRepository;

    public List<Rol> getAllRoles() {
        return rolRepository.findAll();
    }

    public Rol saveRol(Rol rol) {
        return rolRepository.save(rol);
    }
}
