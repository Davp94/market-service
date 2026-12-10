package com.blumbit.market_service.auth;

import java.util.LinkedHashSet;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.blumbit.market_service.entities.Permiso;
import com.blumbit.market_service.entities.Rol;
import com.blumbit.market_service.entities.RolUsuario;
import com.blumbit.market_service.entities.Usuario;
import com.blumbit.market_service.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByCorreo(correo)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrad: "+correo));

        Set<GrantedAuthority> authorities = new LinkedHashSet<>();

        for(RolUsuario rolUsuario : usuario.getRolesUsuario()) {
            if(!rolUsuario.isActive()){
                continue;
            }
            Rol rol = rolUsuario.getRol();
            authorities.add(new SimpleGrantedAuthority("ROLE_"
            +rol.getNombres().toUpperCase()));

            for(Permiso permiso : rol.getPermisos()) {
                authorities.add(new SimpleGrantedAuthority(permiso.getSubject()+":"+permiso.getAction()));
            }
        }
        return User.builder()
                .username(usuario.getCorreo())
                .password(usuario.getPassword())
                .authorities(authorities)
                .build();
    }

}
