package com.blumbit.market_service.auth.dto;

import java.util.List;

public record AuthResponseDto(
    String token,
    String correo,
    long expiresIn,
    List<String> authorities
) {

}
