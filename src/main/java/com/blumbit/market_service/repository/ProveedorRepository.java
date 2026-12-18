package com.blumbit.market_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blumbit.market_service.entities.Proveedor;

public interface ProveedorRepository extends JpaRepository<Proveedor, Integer> {
}
