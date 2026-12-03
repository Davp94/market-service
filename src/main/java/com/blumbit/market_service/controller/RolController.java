package com.blumbit.market_service.controller;

import java.net.URI;
import java.net.URL;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.blumbit.market_service.dto.roles.RolRequestDto;
import com.blumbit.market_service.dto.roles.RolResponseDto;
import com.blumbit.market_service.service.spec.IRolService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;


@RequiredArgsConstructor 
@RequestMapping("/api/roles")
@RestController 
public class RolController {

    private final IRolService rolService;

    @GetMapping() 
    public ResponseEntity<List<RolResponseDto>> getAllRoles() {
        return ResponseEntity.ok(rolService.getAllRoles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RolResponseDto> getRolById(@PathVariable Integer id) {
        return ResponseEntity.ok(rolService.getRolById(id));
    }

    @PostMapping 
    public ResponseEntity<RolResponseDto> createRol(@RequestBody RolRequestDto rol) {
        RolResponseDto createdRol = rolService.createRol(rol);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
        .buildAndExpand(createdRol.getId()).toUri();
        return ResponseEntity.created(location).body(createdRol);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RolResponseDto> putMethodName(@PathVariable Integer id, @RequestBody RolRequestDto rol) {    
        return ResponseEntity.ok(rolService.updateRol(id, rol));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRol(@PathVariable Integer id) {
        rolService.deleteRol(id);
        return ResponseEntity.noContent().build();
    }
    
}
