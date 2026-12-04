package com.blumbit.market_service.dto.roles;

import java.util.List;

import com.blumbit.market_service.dto.permisos.PermisoResponseDto;
import com.blumbit.market_service.entities.Rol;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter
@Builder  
@NoArgsConstructor 
@AllArgsConstructor 
public class RolResponseDto {

    private Integer id;
    private String nombres;
    private String descripcion;
    private List<PermisoResponseDto> permisos;

    public static RolResponseDto fromEntity(Rol rol) {
        List<PermisoResponseDto> permisosDto = rol.getPermisos() == null 
                ? List.of()
                : rol.getPermisos().stream()
                    .map(PermisoResponseDto::fromEntity)
                    .toList();
        return RolResponseDto.builder()
                .id(rol.getId())
                .nombres(rol.getNombres())
                .descripcion(rol.getDescripcion())
                .permisos(permisosDto)
                .build();
    }

}
