package com.blumbit.market_service.auth;

import com.blumbit.market_service.auth.dto.AuthResponseDto;
import com.blumbit.market_service.auth.dto.LoginRequestDto;

public interface IAuthService {

    AuthResponseDto login(LoginRequestDto request);
}
