package com.co.coservanguard_backend.service;

import com.co.coservanguard_backend.dto.ClienteDTO;
import com.co.coservanguard_backend.entity.Cliente;
import com.co.coservanguard_backend.interfaces.services.ClienteServiceInterface;
import com.co.coservanguard_backend.repository.ClienteRepository;

import org.springframework.stereotype.Service;

@Service

public class ClienteService implements ClienteServiceInterface {


    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public ClienteDTO crearCliente(ClienteDTO clienteDTO) {
            Cliente cliente = new Cliente();
            cliente.setNombre(clienteDTO.getNombre());
            cliente.setNit(clienteDTO.getNit());
            cliente.setTelefono(clienteDTO.getTelefono());
            cliente.setEmail(clienteDTO.getEmail());

     Cliente save = clienteRepository.save(cliente);

     return new ClienteDTO(save.getNombre(), save.getNit(), save.getTelefono(), save.getEmail());
    }
}
