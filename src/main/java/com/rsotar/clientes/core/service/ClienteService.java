package com.rsotar.clientes.core.service;

import com.rsotar.clientes.core.model.ClienteDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ClienteService {

    ClienteDTO buscarClientePorNombre(String nome);
    ResponseEntity borrarClientePorId(Long id);
    ClienteDTO modificarCliente(ClienteDTO clienteDTO);
    List<ClienteDTO> insertarClientes(List<ClienteDTO> clientes);
}
