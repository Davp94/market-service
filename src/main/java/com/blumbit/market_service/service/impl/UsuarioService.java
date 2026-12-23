package com.blumbit.market_service.service.impl;

import java.time.Instant;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.blumbit.market_service.dto.usuarios.UsuarioRequestDto;
import com.blumbit.market_service.dto.usuarios.UsuarioResponseDto;
import com.blumbit.market_service.entities.Rol;
import com.blumbit.market_service.entities.RolUsuario;
import com.blumbit.market_service.entities.Sucursal;
import com.blumbit.market_service.entities.SucursalUsuario;
import com.blumbit.market_service.entities.Usuario;
import com.blumbit.market_service.exception.ResourceNotFoundException;
import com.blumbit.market_service.mapper.UsuarioMapper;
import com.blumbit.market_service.repository.RolRepository;
import com.blumbit.market_service.repository.RolUsuarioRepository;
import com.blumbit.market_service.repository.SucursalRepository;
import com.blumbit.market_service.repository.SucursalUsuarioRepository;
import com.blumbit.market_service.repository.UsuarioRepository;
import com.blumbit.market_service.service.spec.IUsuarioService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor 
@Service 
public class UsuarioService implements IUsuarioService{
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final RolUsuarioRepository rolUsuarioRepository;
    private final SucursalRepository sucursalRepository;
    private final SucursalUsuarioRepository sucursalUsuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;


    @Override
    @Transactional(readOnly = true)
    public List<UsuarioResponseDto> getAllUsuarios() {
        return usuarioMapper.toResponseDtoList(usuarioRepository.findAll());
    }
    @Override
    @Transactional(readOnly = true)
    public UsuarioResponseDto getUsuarioById(Integer id) {
        Usuario usuarioRetrieved = usuarioRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuario", id));
        return usuarioMapper.toResponseDto(usuarioRetrieved);
    }

    @Override
    @Transactional
    public UsuarioResponseDto createUsuario(UsuarioRequestDto dto) {

        if(usuarioRepository.existByNombre(dto.nombre())) {
            throw new RuntimeException("Nombre ya registrado");
        }
        Usuario usuarioToSave = usuarioMapper.toEntity(dto);
        usuarioToSave.setPassword(passwordEncoder.encode(usuarioToSave.getPassword()));
        Usuario usuario = usuarioRepository.save(usuarioToSave);
        assignRoles(usuario, dto.rolesIds());
        assignSucursales(usuario, dto.sucursalesIds());
        return usuarioMapper.toResponseDto(usuario);
    }

    @Override
    @Transactional
    public UsuarioResponseDto updateUsuario(Integer id, UsuarioRequestDto dto) {
        Usuario usuarioRetrieved = usuarioRepository.findById(id).orElse(null);
        if (usuarioRetrieved == null) {
            return null;
        }
        usuarioMapper.updateEntityFromDto(dto, usuarioRetrieved);
        usuarioRetrieved.setPassword(passwordEncoder.encode(dto.password()));
        usuarioRepository.save(usuarioRetrieved);
        if(dto.rolesIds() != null){
            rolUsuarioRepository.deleteByUsuarioId(id);
            usuarioRetrieved.getRolesUsuario().clear();
            assignRoles(usuarioRetrieved, dto.rolesIds());
        }
        if(dto.sucursalesIds() != null){
            sucursalUsuarioRepository.deleteByUsuarioId(id);
            usuarioRetrieved.getSucursalesUsuario().clear();
            assignSucursales(usuarioRetrieved, dto.sucursalesIds());
        }
        return usuarioMapper.toResponseDto(usuarioRetrieved);
    }

    @Override
    @Transactional
    public void deleteUsuario(Integer id) {
        rolUsuarioRepository.deleteByUsuarioId(id);
        sucursalUsuarioRepository.deleteByUsuarioId(id);
        usuarioRepository.deleteById(id);
    }

    private void assignRoles(Usuario usuario, List<Integer> rolesIds) {
        if(rolesIds == null || rolesIds.isEmpty()) {
            return;
        }
        List<Rol> roles = rolRepository.findAllById(rolesIds);
        List<RolUsuario> rolUsuarios = roles.stream()
            .map(rol -> new RolUsuario(null, Instant.now(), true, usuario, rol ))
            .toList();
        List<RolUsuario> saved = rolUsuarioRepository.saveAll(rolUsuarios);
        usuario.getRolesUsuario().addAll(saved);
    }

    private void assignSucursales(Usuario usuario, List<Integer> sucursalesIds) {
        if(sucursalesIds == null || sucursalesIds.isEmpty()) {
            return;
        }
        List<Sucursal> sucursales = sucursalRepository.findAllById(sucursalesIds);
        List<SucursalUsuario> sucursalUsuarios = sucursales.stream()
            .map(sucursal -> new SucursalUsuario(null, usuario, sucursal, null))
            .toList();
        List<SucursalUsuario> saved = sucursalUsuarioRepository.saveAll(sucursalUsuarios);
        usuario.getSucursalesUsuario().addAll(saved);
    }
    
}
