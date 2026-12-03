package com.blumbit.market_service.repository;

import org.springframework.data.repository.ListCrudRepository;

import com.blumbit.market_service.entities.Usuario;

public interface UsuarioRepository extends ListCrudRepository<Usuario, Integer>{

}
