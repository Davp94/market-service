package com.blumbit.market_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blumbit.market_service.entities.Rol;

public interface RolRepository extends JpaRepository<Rol, Integer> {
    
}
