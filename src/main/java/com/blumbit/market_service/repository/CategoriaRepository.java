package com.blumbit.market_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blumbit.market_service.entities.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}
