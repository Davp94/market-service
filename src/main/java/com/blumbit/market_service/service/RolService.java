package com.blumbit.market_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blumbit.market_service.entities.Rol;
import com.blumbit.market_service.repository.RolRepository;

@Service 
public class RolService implements IRolService{

    private final RolRepository rolRepository;

    RolService(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public List<Rol> getAllRoles() {
        return rolRepository.findAll();
    }

    @Override
    public Rol getRolById(Integer id) {
        return rolRepository.findById(id).orElse(null);
    }

    @Override
    public Rol createRol(Rol rol) {
        return rolRepository.save(rol);
    }

    @Override
    public Rol updateRol(Integer id, Rol rol) {
        Rol rolRetrieved = getRolById(id);
        if(rolRetrieved != null) {
            rolRetrieved.setNombres(rol.getNombres());
            rolRetrieved.setDescripcion(rol.getDescripcion());
        }
        rolRepository.save(rolRetrieved);
        return rolRetrieved;
    }

    @Override
    public void deleteRol(Integer id) {
        rolRepository.deleteById(id);
    }
}
