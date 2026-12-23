package com.blumbit.market_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blumbit.market_service.entities.Compra;

public interface CompraRepository extends JpaRepository<Compra, Integer> {

    boolean existsByCodigo(String codigo);
}
