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

import com.blumbit.market_service.entities.Rol;
import com.blumbit.market_service.service.IRolService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;


@RequiredArgsConstructor 
@RequestMapping("/api/roles")
@RestController 
public class RolController {

    private final IRolService rolService;

    @GetMapping() 
    public ResponseEntity<List<Rol>> getAllRoles() {
        return ResponseEntity.ok(rolService.getAllRoles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rol> getRolById(@PathVariable Integer id) {
        return ResponseEntity.ok(rolService.getRolById(id));
    }

    @PostMapping 
    public ResponseEntity<Rol> createRol(@RequestBody Rol rol) {
        Rol createdRol = rolService.createRol(rol);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
        .buildAndExpand(createdRol.getId()).toUri();
        return ResponseEntity.created(location).body(createdRol);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Rol> putMethodName(@PathVariable Integer id, @RequestBody Rol rol) {    
        return ResponseEntity.ok(rolService.updateRol(id, rol));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRol(@PathVariable Integer id) {
        rolService.deleteRol(id);
        return ResponseEntity.noContent().build();
    }
    
}
