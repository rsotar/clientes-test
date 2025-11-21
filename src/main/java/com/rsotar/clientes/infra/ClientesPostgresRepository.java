package com.rsotar.clientes.infra;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientesPostgresRepository extends JpaRepository<ClientesEntity, Long> {

    Optional<ClientesEntity> findTopByNombreContainsIgnoreCase(String nombre);
}
