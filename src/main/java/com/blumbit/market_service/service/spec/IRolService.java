package com.blumbit.market_service.service.spec;

import java.util.List;

import com.blumbit.market_service.dto.roles.RolRequestDto;
import com.blumbit.market_service.dto.roles.RolResponseDto;

public interface IRolService {

    List<RolResponseDto> getAllRoles();

    RolResponseDto getRolById(Integer id);

    RolResponseDto createRol(RolRequestDto rol);

    RolResponseDto updateRol(Integer id, RolRequestDto rol);

    void deleteRol(Integer id);
}
