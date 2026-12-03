package com.blumbit.market_service.service.impl;

import java.util.List;

import com.blumbit.market_service.dto.roles.RolRequestDto;
import com.blumbit.market_service.dto.roles.RolResponseDto;
import com.blumbit.market_service.service.spec.IRolService;

public class MockRolService implements IRolService {

    @Override
    public List<RolResponseDto> getAllRoles() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAllRoles'");
    }

    @Override
    public RolResponseDto getRolById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getRolById'");
    }

    @Override
    public RolResponseDto createRol(RolRequestDto rol) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createRol'");
    }

    @Override
    public RolResponseDto updateRol(Integer id, RolRequestDto rol) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateRol'");
    }

    @Override
    public void deleteRol(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteRol'");
    }

    

}
