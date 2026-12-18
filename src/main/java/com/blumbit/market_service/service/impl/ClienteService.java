package com.blumbit.market_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blumbit.market_service.dto.clientes.ClienteRequestDto;
import com.blumbit.market_service.dto.clientes.ClienteResponseDto;
import com.blumbit.market_service.entities.Cliente;
import com.blumbit.market_service.exception.ResourceNotFoundException;
import com.blumbit.market_service.mapper.ClienteMapper;
import com.blumbit.market_service.repository.ClienteRepository;
import com.blumbit.market_service.service.spec.IClienteService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteService implements IClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    @Override
    public List<ClienteResponseDto> getAllClientes() {
        return clienteMapper.toResponseDtoList(clienteRepository.findAll());
    }

    @Override
    public ClienteResponseDto getClienteById(Integer id) {
        return clienteMapper.toResponseDto(findCliente(id));
    }

    @Override
    public ClienteResponseDto createCliente(ClienteRequestDto dto) {
        Cliente cliente = clienteMapper.toEntity(dto);
        if (cliente.getEstado() == null) {
            cliente.setEstado(true);
        }
        return clienteMapper.toResponseDto(clienteRepository.save(cliente));
    }

    @Override
    public ClienteResponseDto updateCliente(Integer id, ClienteRequestDto dto) {
        Cliente cliente = findCliente(id);
        clienteMapper.updateEntityFromDto(dto, cliente);
        return clienteMapper.toResponseDto(clienteRepository.save(cliente));
    }

    @Override
    public void deleteCliente(Integer id) {
        clienteRepository.delete(findCliente(id));
    }

    private Cliente findCliente(Integer id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", id));
    }
}
