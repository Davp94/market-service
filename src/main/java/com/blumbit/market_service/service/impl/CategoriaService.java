package com.blumbit.market_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blumbit.market_service.dto.categorias.CategoriaRequestDto;
import com.blumbit.market_service.dto.categorias.CategoriaResponseDto;
import com.blumbit.market_service.entities.Categoria;
import com.blumbit.market_service.exception.ResourceNotFoundException;
import com.blumbit.market_service.repository.CategoriaRepository;
import com.blumbit.market_service.service.spec.ICategoriaService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoriaService implements ICategoriaService {

    private final CategoriaRepository categoriaRepository;

    @Override
    public List<CategoriaResponseDto> getAllCategorias() {
        return categoriaRepository.findAll().stream()
                .map(CategoriaResponseDto::fromEntity)
                .toList();
    }

    @Override
    public CategoriaResponseDto getCategoriaById(Integer id) {
        return categoriaRepository.findById(id)
                .map(CategoriaResponseDto::fromEntity)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria", id));
    }

    @Override
    public CategoriaResponseDto createCategoria(CategoriaRequestDto dto) {
        Categoria categoria = categoriaRepository.save(dto.toEntity());
        return CategoriaResponseDto.fromEntity(categoria);
    }

    @Override
    public CategoriaResponseDto updateCategoria(Integer id, CategoriaRequestDto dto) {
        Categoria categoria = findCategoria(id);
        categoria.setNombre(dto.getNombre());
        categoria.setDescripcion(dto.getDescripcion());
        return CategoriaResponseDto.fromEntity(categoriaRepository.save(categoria));
    }

    @Override
    public void deleteCategoria(Integer id) {
        categoriaRepository.delete(findCategoria(id));
    }

    private Categoria findCategoria(Integer id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria", id));
    }
}
