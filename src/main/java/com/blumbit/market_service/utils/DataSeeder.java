package com.blumbit.market_service.utils;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.blumbit.market_service.entities.Permiso;
import com.blumbit.market_service.entities.Rol;
import com.blumbit.market_service.entities.RolUsuario;
import com.blumbit.market_service.entities.Usuario;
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
    private final PasswordEncoder passwordEncoder;

    @Value("${application.seeder.password:ChangeMe123!}")
    private String seedPassword;

    @Override
    public void run(ApplicationArguments args) {
        List<String> actions = List.of("crear", "actualizar", "listar", "eliminar");
        List<String> subjects = List.of("usuarios", "roles", "permisos", "productos",
            "categorias", "compras", "ventas", "inventario", "sucursales", "almacenes",
            "clientes", "proveedores");
        Map<String, Set<String>> roleSubjects = new LinkedHashMap<>();
        roleSubjects.put("admin", Set.copyOf(subjects));
        roleSubjects.put("rrhh", Set.of("usuarios", "roles", "permisos"));
        roleSubjects.put("ventas", Set.of("ventas", "clientes"));
        roleSubjects.put("inventario", Set.of(
            "sucursales", "almacenes", "inventario", "productos", "compras", "proveedores"));

        List<Permiso> permisos = seedPermissions(actions, subjects);
        Map<String, Rol> roles = seedRoles(roleSubjects, permisos);
        seedUsers(roles);
    }

    private List<Permiso> seedPermissions(List<String> actions, List<String> subjects) {
        Map<String, Permiso> existingPermissions = permisoRepository.findAll().stream()
            .collect(Collectors.toMap(
                this::permissionKey,
                Function.identity(),
                (existing, duplicate) -> existing));
        List<Permiso> newPermissions = new ArrayList<>();

        for (String subject : subjects) {
            for (String action : actions) {
                String key = permissionKey(subject, action);
                if (!existingPermissions.containsKey(key)) {
                    newPermissions.add(new Permiso(
                        null,
                        action + " " + subject,
                        "Permite " + action + " " + subject,
                        subject,
                        action,
                        new HashSet<>()));
                }
            }
        }

        permisoRepository.saveAll(newPermissions);
        return permisoRepository.findAll();
    }

    private Map<String, Rol> seedRoles(
        Map<String, Set<String>> roleSubjects,
        List<Permiso> permisos
    ) {
        Map<String, Rol> roles = rolRepository.findAll().stream()
            .collect(Collectors.toMap(
                rol -> rol.getNombres().toLowerCase(Locale.ROOT),
                Function.identity(),
                (existing, duplicate) -> existing));

        for (Map.Entry<String, Set<String>> roleEntry : roleSubjects.entrySet()) {
            String roleName = roleEntry.getKey();
            Rol rol = roles.computeIfAbsent(roleName, name -> {
                Rol newRole = new Rol();
                newRole.setNombres(name);
                newRole.setDescripcion("Rol " + name);
                newRole.setPermisos(new HashSet<>());
                return newRole;
            });
            Set<Permiso> rolePermissions = permisos.stream()
                .filter(permiso -> roleEntry.getValue().contains(permiso.getSubject()))
                .collect(Collectors.toSet());
            rol.setPermisos(rolePermissions);
            roles.put(roleName, rolRepository.save(rol));
        }

        return roles;
    }

    private void seedUsers(Map<String, Rol> roles) {
        Faker faker = new Faker(new Locale("es"), new Random(2026));
        for (String roleName : List.of("admin", "rrhh", "ventas", "inventario")) {
            String email = roleName + "@market-service.local";
            Usuario usuario = usuarioRepository.findByCorreo(email)
                .orElseGet(() -> usuarioRepository.save(new Usuario(
                    null,
                    faker.name().fullName(),
                    email,
                    passwordEncoder.encode(seedPassword),
                    new ArrayList<>())));

            Rol rol = roles.get(roleName);
            if (!rolUsuarioRepository.existsByUsuario_IdAndRol_Id(usuario.getId(), rol.getId())) {
                rolUsuarioRepository.save(new RolUsuario(
                    null,
                    Instant.now(),
                    true,
                    usuario,
                    rol));
            }
        }
    }

    private String permissionKey(Permiso permiso) {
        return permissionKey(permiso.getSubject(), permiso.getAction());
    }

    private String permissionKey(String subject, String action) {
        return subject + ":" + action;
    }
}
