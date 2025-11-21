package com.rsotar.clientes.core.model;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import org.springframework.lang.NonNull;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record ClienteDTO(

        Long id,
        @NonNull
        String nombre,
        @NonNull
        String apellido,
        String celular,
        @NonNull
        String email,
        @NonNull
        String cuit,
        String razonSocial) {
}
