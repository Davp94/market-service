package com.blumbit.market_service.dto.usuarios;

import java.util.List;

import com.blumbit.market_service.validation.annotation.UniqueEmail;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UsuarioRequestDto(
    @NotNull @NotBlank @Size(max = 50) String nombre,
    @NotBlank @Email @Size(max = 100) @UniqueEmail String correo,
    @NotNull @NotBlank @Pattern(
        regexp = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[^A-Za-z0-9]).{8,16}$"
    ) String password,
    @NotEmpty List<Integer> rolesIds
) {

}
