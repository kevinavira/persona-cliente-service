package com.ejemplo.persona_cliente_service.controller;

import com.ejemplo.persona_cliente_service.personacliente.entity.Movimiento;
import com.ejemplo.persona_cliente_service.service.MovimientoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/movimientos")
public class MovimientoController {
    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @PostMapping
    public ResponseEntity<?> registrarMovimiento(@RequestBody Movimiento movimiento) {
        try {
            Movimiento saved = movimientoService.registrarMovimiento(movimiento);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @GetMapping("/reportes")
    public ResponseEntity<List<Movimiento>> obtenerReporte(
            @RequestParam String numeroCuenta,
            @RequestParam String fechaInicio,
            @RequestParam String fechaFin) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
        LocalDateTime inicio = LocalDateTime.parse(fechaInicio, formatter);
        LocalDateTime fin = LocalDateTime.parse(fechaFin, formatter);

        List<Movimiento> movimientos = movimientoService.obtenerMovimientosPorFechaYCuenta(numeroCuenta, inicio, fin);
        return ResponseEntity.ok(movimientos);
    }
}
