package com.blumbit.market_service.service;

import java.util.List;

import com.blumbit.market_service.entities.Rol;

public interface IRolService {

    List<Rol> getAllRoles();

    Rol getRolById(Integer id);

    Rol createRol(Rol rol);

    Rol updateRol(Integer id, Rol rol);

    void deleteRol(Integer id);
}
