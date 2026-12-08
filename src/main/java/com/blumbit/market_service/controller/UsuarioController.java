package com.blumbit.market_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blumbit.market_service.dto.usuarios.UsuarioRequestDto;
import com.blumbit.market_service.dto.usuarios.UsuarioResponseDto;
import com.blumbit.market_service.service.spec.IUsuarioService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;



@RestController 
@RequestMapping("/usuario") 
@RequiredArgsConstructor 
public class UsuarioController {

    private final IUsuarioService usuarioService;


    @GetMapping
    public ResponseEntity<List<UsuarioResponseDto>> getAllUsuarios() {
        return ResponseEntity.ok(usuarioService.getAllUsuarios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDto> getUsuarioById(@PathVariable Integer id) {
        return ResponseEntity.ok(usuarioService.getUsuarioById(id));
    }
    
    @PostMapping 
    public ResponseEntity<UsuarioResponseDto> createUsuario(@RequestBody @Valid UsuarioRequestDto dto) {
        return ResponseEntity.created(null)
        .body(usuarioService.createUsuario(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDto> updateUsuario(@PathVariable Integer id, @RequestBody UsuarioRequestDto dto) {
        UsuarioResponseDto updateUsuario = usuarioService.updateUsuario(id, dto);
        return ResponseEntity.ok(updateUsuario);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Integer id){
        usuarioService.deleteUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
