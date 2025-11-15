package com.ejemplo.persona_cliente_service.repository;

import com.ejemplo.persona_cliente_service.personacliente.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByClienteId(String clienteId);
}
