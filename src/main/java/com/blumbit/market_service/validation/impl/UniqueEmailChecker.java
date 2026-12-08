package com.blumbit.market_service.validation.impl;

import org.springframework.stereotype.Service;

import com.blumbit.market_service.repository.UsuarioRepository;
import com.blumbit.market_service.validation.spec.IUniqueEmailChecker;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor 
@Service 
public class UniqueEmailChecker implements IUniqueEmailChecker{

    private final UsuarioRepository usuarioRepository;

    @Override
    public boolean isUniqueEmail(String email) {
        return !usuarioRepository.existByEmail(email);
    }

}
