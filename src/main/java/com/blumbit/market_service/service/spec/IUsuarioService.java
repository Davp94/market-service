package com.blumbit.market_service.service.spec;

import java.util.List;

import com.blumbit.market_service.dto.usuarios.UsuarioRequestDto;
import com.blumbit.market_service.dto.usuarios.UsuarioResponseDto;

public interface IUsuarioService {

    List<UsuarioResponseDto> getAllUsuarios();

    UsuarioResponseDto getUsuarioById(Integer id);
    
    UsuarioResponseDto createUsuario(UsuarioRequestDto dto);
    
    UsuarioResponseDto updateUsuario(Integer id, UsuarioRequestDto dto);

    void deleteUsuario(Integer id);

}
