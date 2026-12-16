package com.blumbit.market_service.service.spec;

import java.util.List;

import com.blumbit.market_service.dto.categorias.CategoriaRequestDto;
import com.blumbit.market_service.dto.categorias.CategoriaResponseDto;

public interface ICategoriaService {

    List<CategoriaResponseDto> getAllCategorias();

    CategoriaResponseDto getCategoriaById(Integer id);

    CategoriaResponseDto createCategoria(CategoriaRequestDto dto);

    CategoriaResponseDto updateCategoria(Integer id, CategoriaRequestDto dto);

    void deleteCategoria(Integer id);
}
