package com.blumbit.market_service.service;

import java.util.List;

import com.blumbit.market_service.entities.Rol;

public class MockRolService implements IRolService {

    @Override
    public List<Rol> getAllRoles() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAllRoles'");
    }

    @Override
    public Rol getRolById(Integer id) {
        return new Rol(id, "Mock Role", "This is a mock role for testing purposes.");
    }

    @Override
    public Rol createRol(Rol rol) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createRol'");
    }

    @Override
    public Rol updateRol(Integer id, Rol rol) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateRol'");
    }

    @Override
    public void deleteRol(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteRol'");
    }

}
