package com.rsotar.clientes.web.controller;

import com.rsotar.clientes.core.model.ClienteDTO;
import com.rsotar.clientes.core.service.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClientesController {

    private final ClienteService clienteService;

    public ClientesController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ResponseEntity<List<ClienteDTO>> insertarClientes(@RequestBody List<ClienteDTO> clientes) {
        return ResponseEntity.ok(clienteService.insertarClientes(clientes));
    }

    @GetMapping("/{nombre}")
    public ResponseEntity<ClienteDTO> getClienteByNombre(@PathVariable String nombre) {
        return ResponseEntity.ok(clienteService.buscarClientePorNombre(nombre));
    }

    @PutMapping
    public ResponseEntity<ClienteDTO> modificarCliente(@RequestBody ClienteDTO cliente) {
        return ResponseEntity.ok(clienteService.modificarCliente(cliente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity eliminarCliente(@PathVariable Long id) {
        return clienteService.borrarClientePorId(id);
    }
}
