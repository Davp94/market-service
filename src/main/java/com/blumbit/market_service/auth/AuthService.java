package com.blumbit.market_service.auth;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.blumbit.market_service.auth.dto.AuthResponseDto;
import com.blumbit.market_service.auth.dto.LoginRequestDto;
import com.blumbit.market_service.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class AuthService implements IAuthService{
    
    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService customUserDetailsService;

    @Value("${application.security.jwt.expiration-ms}")
    private Long expirationMs;

    @Override
    public AuthResponseDto login(LoginRequestDto request) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.correo(), request.password()));
        UserDetails userDetails = customUserDetailsService.loadUserByUsername(request.correo());
        return buildAuthResponse(userDetails);
    }

    private AuthResponseDto buildAuthResponse(UserDetails userDetails) {
        String token = jwtService.generateToken(userDetails);
        String username = userDetails.getUsername();
        List<String> authorities = userDetails.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority)
            .toList();
        return new AuthResponseDto(
            token,
            username,
            expirationMs,
            authorities
        );
    }

}
