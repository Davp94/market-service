package com.blumbit.market_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blumbit.market_service.dto.usuarios.UsuarioRequestDto;
import com.blumbit.market_service.dto.usuarios.UsuarioResponseDto;
import com.blumbit.market_service.entities.Usuario;
import com.blumbit.market_service.mapper.UsuarioMapper;
import com.blumbit.market_service.repository.UsuarioRepository;
import com.blumbit.market_service.service.spec.IUsuarioService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor 
@Service 
public class UsuarioService implements IUsuarioService{
    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;


    @Override
    public List<UsuarioResponseDto> getAllUsuarios() {
        return usuarioMapper.toResponseDtoList(usuarioRepository.findAll());
    }
    @Override
    public UsuarioResponseDto getUsuarioById(Integer id) {
        return usuarioRepository.findById(id)
            .map(usuarioMapper::toResponseDto)
            .orElse(null);
    }

    @Override
    public UsuarioResponseDto createUsuario(UsuarioRequestDto dto) {
        Usuario usuario = usuarioMapper.toEntity(dto);
        return usuarioMapper.toResponseDto(usuarioRepository.save(usuario));
    }

    @Override
    public UsuarioResponseDto updateUsuario(Integer id, UsuarioRequestDto dto) {
        Usuario usuarioRetrieved = usuarioRepository.findById(id).orElse(null);
        if (usuarioRetrieved == null) {
            return null;
        }
        usuarioMapper.updateEntityFromDto(dto, usuarioRetrieved);
        return usuarioMapper.toResponseDto(usuarioRepository.save(usuarioRetrieved));
    }

    @Override
    public void deleteUsuario(Integer id) {
        usuarioRepository.deleteById(id);
    }
    
}
