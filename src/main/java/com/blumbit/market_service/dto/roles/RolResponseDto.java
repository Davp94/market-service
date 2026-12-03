package com.blumbit.market_service.dto.roles;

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

    public static RolResponseDto fromEntity(Rol rol) {
        return RolResponseDto.builder()
                .id(rol.getId())
                .nombres(rol.getNombres())
                .descripcion(rol.getDescripcion())
                .build();
    }

}
