package com.blumbit.market_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blumbit.market_service.entities.AlmacenProducto;

public interface AlmacenProductoRepository extends JpaRepository<AlmacenProducto, Integer> {

    Optional<AlmacenProducto> findByAlmacenIdAndProductoId(Integer almacenId, Integer productoId);
}
