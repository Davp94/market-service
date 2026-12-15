package com.blumbit.market_service.auth;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blumbit.market_service.auth.dto.AuthResponseDto;
import com.blumbit.market_service.auth.dto.LoginRequestDto;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IAuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> postMethodName(@RequestBody LoginRequestDto dto) {
        
        return ResponseEntity.ok(authService.login(dto));
    }
    
}
