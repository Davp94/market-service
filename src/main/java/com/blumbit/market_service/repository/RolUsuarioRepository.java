package com.blumbit.market_service.repository;

import org.springframework.data.repository.ListCrudRepository;

import com.blumbit.market_service.entities.RolUsuario;

public interface RolUsuarioRepository extends ListCrudRepository<RolUsuario, Integer>{

    //Query Method
    void deleteByUsuarioId(Integer usuarioId); // delete from role_user where usuario_id = $1
    boolean existsByUsuario_IdAndRol_Id(Integer usuarioId, Integer rolId);

}
