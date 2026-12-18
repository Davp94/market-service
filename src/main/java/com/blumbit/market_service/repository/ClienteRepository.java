package com.blumbit.market_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blumbit.market_service.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
