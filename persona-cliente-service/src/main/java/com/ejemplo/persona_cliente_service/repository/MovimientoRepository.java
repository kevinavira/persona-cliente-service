package com.ejemplo.persona_cliente_service.repository;

import com.ejemplo.persona_cliente_service.personacliente.entity.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
    List<Movimiento> findByNumeroCuentaAndFechaBetween(String numeroCuenta, LocalDateTime start, LocalDateTime end);
}
