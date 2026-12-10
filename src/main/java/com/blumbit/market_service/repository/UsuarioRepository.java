package com.blumbit.market_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;

import com.blumbit.market_service.entities.Usuario;

public interface UsuarioRepository extends ListCrudRepository<Usuario, Integer>{

    Optional<Usuario> findByCorreo(String email);

    @Query(value = "select exist(select 1 from users where email = ?1)", nativeQuery = true)
    boolean existByEmail(String email); 
    
    @Query(value = "select exist(select 1 from users where name = ?1)", nativeQuery = true)
    boolean existByNombre(String nombre); 
}
