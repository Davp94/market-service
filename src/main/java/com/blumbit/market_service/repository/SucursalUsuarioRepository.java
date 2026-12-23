package com.blumbit.market_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blumbit.market_service.entities.SucursalUsuario;

public interface SucursalUsuarioRepository extends JpaRepository<SucursalUsuario, Integer> {

    List<SucursalUsuario> findByUsuario_Id(Integer usuarioId);

    List<SucursalUsuario> findBySucursal_Id(Integer sucursalId);

    boolean existsByUsuario_IdAndSucursal_Id(Integer usuarioId, Integer sucursalId);

    void deleteByUsuarioId(Integer usuarioId);

}
