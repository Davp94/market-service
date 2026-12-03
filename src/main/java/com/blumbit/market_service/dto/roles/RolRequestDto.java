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
public class RolRequestDto {

    private String nombres;
    private String descripcion;

    public static Rol toEntity(RolRequestDto dto) {
        return Rol.builder()
                .nombres(dto.getNombres())
                .descripcion(dto.getDescripcion())
                .build();
    }
}
