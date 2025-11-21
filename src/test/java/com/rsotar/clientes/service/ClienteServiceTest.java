package com.rsotar.clientes.service;

import com.rsotar.clientes.TestUtils;
import com.rsotar.clientes.core.model.ClienteDTO;
import com.rsotar.clientes.core.service.ClienteServiceImpl;
import com.rsotar.clientes.infra.ClientesEntity;
import com.rsotar.clientes.infra.ClientesPostgresRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
class ClienteServiceTest {

    @Mock
    private ClientesPostgresRepository postgresRepository;
    @InjectMocks
    private ClienteServiceImpl  clienteService;

    ClientesEntity clientesEntity = TestUtils.getClientEntity();
    List<ClientesEntity> entitiesMock = List.of(clientesEntity);

    ClienteDTO clienteDTO = TestUtils.getClienteDTO();
    List<ClienteDTO> dtosMock = List.of(clienteDTO);

    @Test
    void insertarClienteOK() {
        when(postgresRepository.saveAll(Mockito.anyIterable())).thenReturn(entitiesMock);

        List<ClienteDTO> result = clienteService.insertarClientes(dtosMock);

        verify(postgresRepository, Mockito.times(1)).saveAll(Mockito.anyIterable());
        Assertions.assertEquals(entitiesMock.size(), result.size());
        Assertions.assertEquals(entitiesMock.get(0).getId(), result.get(0).id());
    }

    @Test
    void buscarClientePorNombreOK() {
        when(postgresRepository.findTopByNombreContainsIgnoreCase(Mockito.anyString())).thenReturn(Optional.of(clientesEntity));

        ClienteDTO result = clienteService.buscarClientePorNombre(clienteDTO.nombre());

        verify(postgresRepository, Mockito.times(1)).findTopByNombreContainsIgnoreCase(Mockito.anyString());
        Assertions.assertEquals(clientesEntity.getId(), result.id());

    }

    @Test
    void borrarClienteOK() {
        when(postgresRepository.findById(Mockito.anyLong())).thenReturn(Optional.of(clientesEntity));

        ResponseEntity<Void> result = clienteService.borrarClientePorId(clientesEntity.getId());

        verify(postgresRepository, Mockito.times(1)).findById(Mockito.anyLong());
        Assertions.assertTrue(result.getStatusCode().is2xxSuccessful());
    }

    @Test
    void modificarClienteOK() {
        ClienteDTO nuevoCliente = TestUtils.getClienteDTOModificar();
        ClientesEntity clienteNuevoEntity = TestUtils.getClientNuevoEntity();

        when(postgresRepository.findById(Mockito.anyLong())).thenReturn(Optional.of(clientesEntity));
        when(postgresRepository.save(Mockito.any())).thenReturn(clienteNuevoEntity);

        ClienteDTO result = clienteService.modificarCliente(nuevoCliente);

        verify(postgresRepository, Mockito.times(1)).findById(Mockito.anyLong());
        verify(postgresRepository, Mockito.times(1)).save(Mockito.any(ClientesEntity.class));

        Assertions.assertNotEquals(clientesEntity.getApellido(), result.id());
        Assertions.assertEquals(clienteNuevoEntity.getApellido(), result.apellido());
    }
}
