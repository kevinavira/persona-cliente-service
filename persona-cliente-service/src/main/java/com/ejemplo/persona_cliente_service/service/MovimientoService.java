package com.ejemplo.persona_cliente_service.service;

import com.ejemplo.persona_cliente_service.personacliente.entity.Cuenta;
import com.ejemplo.persona_cliente_service.personacliente.entity.Movimiento;
import com.ejemplo.persona_cliente_service.repository.CuentaRepository;
import com.ejemplo.persona_cliente_service.repository.MovimientoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MovimientoService {
    private final MovimientoRepository movimientoRepository;
    private final CuentaRepository cuentaRepository;

    public MovimientoService(MovimientoRepository movimientoRepository, CuentaRepository cuentaRepository) {
        this.movimientoRepository = movimientoRepository;
        this.cuentaRepository = cuentaRepository;
    }

    @Transactional
    public Movimiento registrarMovimiento(Movimiento movimiento) {
        Cuenta cuenta = cuentaRepository.findByNumeroCuenta(movimiento.getNumeroCuenta())
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        double nuevoSaldo = cuenta.getSaldoInicial() + movimiento.getValor();

        if (nuevoSaldo < 0) {
            throw new RuntimeException("Saldo no disponible");
        }

        cuenta.setSaldoInicial(nuevoSaldo);
        cuentaRepository.save(cuenta);

        movimiento.setSaldo(nuevoSaldo);
        movimiento.setFecha(LocalDateTime.now());

        return movimientoRepository.save(movimiento);
    }

    public List<Movimiento> obtenerMovimientosPorFechaYCuenta(String numeroCuenta, LocalDateTime inicio, LocalDateTime fin) {
        return movimientoRepository.findByNumeroCuentaAndFechaBetween(numeroCuenta, inicio, fin);
    }
}
