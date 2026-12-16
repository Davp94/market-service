package com.blumbit.market_service.dto.categorias;

import com.blumbit.market_service.entities.Categoria;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaResponseDto {

    private Integer id;
    private String nombre;
    private String descripcion;

    public static CategoriaResponseDto fromEntity(Categoria categoria) {
        return new CategoriaResponseDto(
                categoria.getId(),
                categoria.getNombre(),
                categoria.getDescripcion());
    }
}
