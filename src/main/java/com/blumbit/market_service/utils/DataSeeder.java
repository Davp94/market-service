package com.blumbit.market_service.utils;

import java.util.List;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.blumbit.market_service.repository.PermisoRepository;
import com.blumbit.market_service.repository.RolRepository;
import com.blumbit.market_service.repository.RolUsuarioRepository;
import com.blumbit.market_service.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class DataSeeder implements ApplicationRunner {
    
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PermisoRepository permisoRepository;
    private final RolUsuarioRepository rolUsuarioRepository;

    @Override 
    public void run(ApplicationArguments args) throws Exception {
        
        List<String> actions = List.of("crear", "actualizar", "listar", "eliminar");

        List<String> subject = List.of("usuarios", "roles", "permisos", "productos",
            "categorias", "compras", "ventas", "inventario", "sucursales", "almacenes",
            "clientes", "proveedores"
        );

        List<String> roles = List.of("admin", "rrhh", "ventas", "inventario");
    }

}
