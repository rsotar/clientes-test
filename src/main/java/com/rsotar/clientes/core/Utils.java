package com.rsotar.clientes.core;

import com.rsotar.clientes.core.model.ClienteDTO;
import com.rsotar.clientes.infra.ClientesEntity;

public class Utils {

    public static ClientesEntity dtoToEntity(ClienteDTO clienteDTO) {
        ClientesEntity entity = new ClientesEntity();
        entity.setNombre(clienteDTO.nombre());
        entity.setApellido(clienteDTO.apellido());
        entity.setCelular(clienteDTO.celular());
        entity.setEmail(clienteDTO.email());
        entity.setCuit(clienteDTO.cuit());
        entity.setRazonSocial(clienteDTO.razonSocial());
        return entity;
    }

    public static ClienteDTO entityToDto(ClientesEntity entity) {
        return new ClienteDTO(
                entity.getId(),
                entity.getNombre(),
                entity.getApellido(),
                entity.getCelular(),
                entity.getEmail(),
                entity.getCuit(),
                entity.getRazonSocial()
        );
    }

    public static ClientesEntity dtoToModicarEntity(ClienteDTO clienteDTO, ClientesEntity entity) {
        entity.setNombre(clienteDTO.nombre());
        entity.setApellido(clienteDTO.apellido());
        entity.setCelular(clienteDTO.celular());
        entity.setEmail(clienteDTO.email());
        return entity;
    }
}
