package com.blumbit.market_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blumbit.market_service.entities.Sucursal;

public interface SucursalRepository extends JpaRepository<Sucursal, Integer> {
}
