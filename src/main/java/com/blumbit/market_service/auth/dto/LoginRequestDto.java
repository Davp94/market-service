package com.blumbit.market_service.auth.dto;

import jakarta.validation.constraints.Email;

public record LoginRequestDto(
    @Email String correo,
    String password
){}
