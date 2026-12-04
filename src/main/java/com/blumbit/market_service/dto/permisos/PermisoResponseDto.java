package com.blumbit.market_service.dto.permisos;

import com.blumbit.market_service.entities.Permiso;

public record PermisoResponseDto(
    Integer id,
    String nombre,
    String descripcion,
    String subject,
    String action
){
    public static PermisoResponseDto fromEntity(Permiso permiso) {
        if(permiso == null) {
            return null;
        }
        return new PermisoResponseDto(
            permiso.getId(),
            permiso.getNombre(),
            permiso.getDescripcion(),
            permiso.getSubject(),
            permiso.getAction());
    }
}