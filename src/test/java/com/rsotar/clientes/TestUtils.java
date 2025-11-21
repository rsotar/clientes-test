package com.rsotar.clientes;

import com.rsotar.clientes.core.model.ClienteDTO;
import com.rsotar.clientes.infra.ClientesEntity;

public class TestUtils {

    public static ClientesEntity getClientEntity() {

        ClientesEntity entity1 = new ClientesEntity();
        entity1.setId(1L);
        entity1.setNombre("Luis");
        entity1.setApellido("Luis");
        entity1.setCelular("11558877");
        entity1.setEmail("luis@gmail.com");
        entity1.setCuit("20333448880");
        entity1.setRazonSocial("Luis SA");
        return entity1;
    }

    public static ClientesEntity getClientNuevoEntity() {

        ClientesEntity entity1 = new ClientesEntity();
        entity1.setId(1L);
        entity1.setNombre("Luis");
        entity1.setApellido("Maradona");
        entity1.setCelular("11558877");
        entity1.setEmail("luis@gmail.com");
        entity1.setCuit("20333448880");
        entity1.setRazonSocial("Luis SA");
        return entity1;
    }

    public static ClienteDTO getClienteDTO() {
        return new ClienteDTO(null, "Luis", "Luis", "11558877", "luise@mail.com", "20333448880", "luis");
    }

    public static ClienteDTO getClienteDTOModificar() {
        return new ClienteDTO(1L, "Luis", "Maradona", "11558877", "luise@mail.com", "20333448880", "luis");
    }

}
