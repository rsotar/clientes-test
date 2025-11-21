package com.rsotar.clientes.core.service;

import com.rsotar.clientes.core.Utils;
import com.rsotar.clientes.core.model.ClienteDTO;
import com.rsotar.clientes.core.service.exceptions.ClientNotFoundException;
import com.rsotar.clientes.infra.ClientesEntity;
import com.rsotar.clientes.infra.ClientesPostgresRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static com.rsotar.clientes.core.Utils.dtoToModicarEntity;
import static com.rsotar.clientes.core.Utils.entityToDto;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClientesPostgresRepository postgresRepository;

    public ClienteServiceImpl(ClientesPostgresRepository postgresRepository) {
        this.postgresRepository = postgresRepository;
    }

    @Override
    public ClienteDTO buscarClientePorNombre(String nombre) {
        Optional<ClientesEntity> entity = postgresRepository.findTopByNombreContainsIgnoreCase(nombre);
        if (entity.isPresent()){
            return entityToDto(entity.get());
        } else {
            throw new ClientNotFoundException("No se encontro cliente con el parametro <".concat(nombre).concat(">"));
        }
    }

    @Override
    public ResponseEntity<Void> borrarClientePorId(Long id) {
        Optional<ClientesEntity> entityOptional = postgresRepository.findById(id);
        if (entityOptional.isPresent()) {
            postgresRepository.delete(entityOptional.get());
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Override
    public ClienteDTO modificarCliente(ClienteDTO dto) {
        Optional<ClientesEntity> entity = postgresRepository.findById(dto.id());
        if (entity.isPresent()){
            return entityToDto(postgresRepository.save(dtoToModicarEntity(dto, entity.get())));
        } else {
            throw new ClientNotFoundException("No se encontro cliente con el parametro <".concat(dto.nombre()).concat(">"));
        }
    }

    @Override
    public List<ClienteDTO> insertarClientes(List<ClienteDTO> dtos) {
        List<ClientesEntity> entities = dtos.stream().map(Utils::dtoToEntity).toList();
        return postgresRepository.saveAll(entities).stream().map(Utils::entityToDto).toList();
    }
}
