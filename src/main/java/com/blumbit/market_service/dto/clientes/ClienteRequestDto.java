package com.blumbit.market_service.dto.clientes;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

public record ClienteRequestDto(
    @NotBlank @Size(max = 200) String nombreCompleto,
    @Size(max = 30) String nroIdentificacion,
    @Past LocalDate fechaNacimiento,
    @NotBlank @Size(max = 20) String telefono,
    @Email @Size(max = 150) String correo,
    Boolean estado
) {
}
