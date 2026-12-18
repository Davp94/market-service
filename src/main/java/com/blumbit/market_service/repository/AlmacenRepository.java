package com.blumbit.market_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blumbit.market_service.entities.Almacen;

public interface AlmacenRepository extends JpaRepository<Almacen, Integer> {
}
