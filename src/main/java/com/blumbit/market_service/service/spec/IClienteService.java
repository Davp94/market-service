package com.blumbit.market_service.service.spec;

import java.util.List;

import com.blumbit.market_service.dto.clientes.ClienteRequestDto;
import com.blumbit.market_service.dto.clientes.ClienteResponseDto;

public interface IClienteService {

    List<ClienteResponseDto> getAllClientes();

    ClienteResponseDto getClienteById(Integer id);

    ClienteResponseDto createCliente(ClienteRequestDto dto);

    ClienteResponseDto updateCliente(Integer id, ClienteRequestDto dto);

    void deleteCliente(Integer id);
}
