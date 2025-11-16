package com.ejemplo.persona_cliente_service;

import com.ejemplo.persona_cliente_service.personacliente.entity.Cliente;
import com.ejemplo.persona_cliente_service.personacliente.entity.Cuenta;
import com.ejemplo.persona_cliente_service.personacliente.entity.Movimiento;
import com.ejemplo.persona_cliente_service.repository.ClienteRepository;
import com.ejemplo.persona_cliente_service.repository.CuentaRepository;
import com.ejemplo.persona_cliente_service.repository.MovimientoRepository;
import com.ejemplo.persona_cliente_service.service.ClienteService;
import com.ejemplo.persona_cliente_service.service.CuentaService;
import com.ejemplo.persona_cliente_service.service.MovimientoService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import static org.mockito.ArgumentMatchers.any;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PersonaClienteServiceApplicationTests {

	@Mock
	private ClienteRepository clienteRepository;

	@InjectMocks
	private ClienteService clienteService;

	@Mock
	private CuentaRepository cuentaRepository;

	@InjectMocks
	private CuentaService cuentaService;

	@Mock
	private MovimientoRepository movimientoRepository;
	@InjectMocks
	private MovimientoService movimientoService;


	@Test
	void testCrearCliente() {
		Cliente cliente = new Cliente();
		cliente.setNombre("Juan");
		cliente.setClienteId("cli123");
		cliente.setContrasena("1234");
		cliente.setEstado(true);

		Cliente clienteGuardado = new Cliente();
		clienteGuardado.setId(1L);
		clienteGuardado.setNombre("Juan");
		clienteGuardado.setClienteId("cli123");
		clienteGuardado.setContrasena("1234");
		clienteGuardado.setEstado(true);

		Mockito.when(clienteRepository.save(any(Cliente.class))).thenReturn(clienteGuardado);

		Cliente saved = clienteService.save(cliente);

		assertNotNull(saved);
		assertNotNull(saved.getId());
		assertEquals("Juan", saved.getNombre());
	}

	@Test
	void testFindAllClientes() {
		Cliente c1 = new Cliente();
		c1.setId(1L);
		c1.setNombre("Juan");

		Cliente c2 = new Cliente();
		c2.setId(2L);
		c2.setNombre("Ana");

		List<Cliente> clientes = Arrays.asList(c1, c2);

		Mockito.when(clienteRepository.findAll()).thenReturn(clientes);

		List<Cliente> result = clienteService.findAll();

		assertEquals(2, result.size());
		assertEquals("Juan", result.get(0).getNombre());
	}

	@Test
	void testFindByIdExistente() {
		Cliente cliente = new Cliente();
		cliente.setId(1L);
		cliente.setNombre("Juan");

		Mockito.when(clienteRepository.findByClienteId("1")).thenReturn(Optional.of(cliente));

		Cliente result = clienteService.findByClienteId("1");

		assertEquals("Juan", result.getNombre());
	}

	@Test
	void testFindByIdNoExistente() {
		Mockito.when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			clienteService.findByClienteId("99L");
		});

		assertEquals("Cliente no encontrado", exception.getMessage());
	}
	@Test
	void testUpdateCliente() {
		Cliente clienteExistente = new Cliente();
		clienteExistente.setId(1L);
		clienteExistente.setNombre("Juan");
		clienteExistente.setEstado(true);

		Cliente clienteDetalles = new Cliente();
		clienteDetalles.setNombre("Juan Actualizado");
		clienteDetalles.setEstado(false);

		Mockito.when(clienteRepository.findById(1L)).thenReturn(Optional.of(clienteExistente));
		Mockito.when(clienteRepository.save(Mockito.any(Cliente.class))).thenAnswer(i -> i.getArgument(0));

		Cliente updated = clienteService.update(1L, clienteDetalles);

		assertEquals("Juan Actualizado", updated.getNombre());
		assertFalse(updated.getEstado());
	}

	@Test
	void testDeleteCliente() {
		Mockito.doNothing().when(clienteRepository).deleteById(1L);

		assertDoesNotThrow(() -> clienteService.delete(1L));

		Mockito.verify(clienteRepository, Mockito.times(1)).deleteById(1L);
	}

	@Test
	void testFindByNumeroCuentaExistente() {
		Cuenta cuenta = new Cuenta();
		cuenta.setId(1L);
		cuenta.setNumeroCuenta("12345");
		Mockito.when(cuentaRepository.findByNumeroCuenta("12345")).thenReturn(Optional.of(cuenta));

		Cuenta result = cuentaService.findByNumeroCuenta("12345");
		assertEquals("12345", result.getNumeroCuenta());
	}

	@Test
	void testFindByNumeroCuentaNoExistente() {
		Mockito.when(cuentaRepository.findByNumeroCuenta("99999")).thenReturn(Optional.empty());

		Exception exception = assertThrows(RuntimeException.class, () -> {
			cuentaService.findByNumeroCuenta("99999");
		});

		assertEquals("Cuenta no encontrada", exception.getMessage());
	}

	@Test
	void testRegistrarMovimientoExitoso() {
		Cuenta cuenta = new Cuenta();
		cuenta.setNumeroCuenta("12345");
		cuenta.setSaldoInicial(1000.0);

		Movimiento movimiento = new Movimiento();
		movimiento.setNumeroCuenta("12345");
		movimiento.setValor(-200.0);

		Mockito.when(cuentaRepository.findByNumeroCuenta("12345")).thenReturn(Optional.of(cuenta));
		Mockito.when(cuentaRepository.save(Mockito.any(Cuenta.class))).thenAnswer(i -> i.getArgument(0));
		Mockito.when(movimientoRepository.save(Mockito.any(Movimiento.class))).thenAnswer(i -> i.getArgument(0));

		Movimiento resultado = movimientoService.registrarMovimiento(movimiento);

		assertEquals(800.0, resultado.getSaldo());
		assertNotNull(resultado.getFecha());
		Mockito.verify(cuentaRepository).save(Mockito.any(Cuenta.class));
		Mockito.verify(movimientoRepository).save(Mockito.any(Movimiento.class));
	}

	@Test
	void testRegistrarMovimientoSaldoInsuficiente() {
		Cuenta cuenta = new Cuenta();
		cuenta.setNumeroCuenta("12345");
		cuenta.setSaldoInicial(100.0);

		Movimiento movimiento = new Movimiento();
		movimiento.setNumeroCuenta("12345");
		movimiento.setValor(-200.0);

		Mockito.when(cuentaRepository.findByNumeroCuenta("12345")).thenReturn(Optional.of(cuenta));

		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			movimientoService.registrarMovimiento(movimiento);
		});

		assertEquals("Saldo no disponible", exception.getMessage());
		Mockito.verify(cuentaRepository, Mockito.never()).save(Mockito.any());
		Mockito.verify(movimientoRepository, Mockito.never()).save(Mockito.any());
	}

	@Test
	void testRegistrarMovimientoCuentaNoEncontrada() {
		Movimiento movimiento = new Movimiento();
		movimiento.setNumeroCuenta("99999");
		movimiento.setValor(100.0);

		Mockito.when(cuentaRepository.findByNumeroCuenta("99999")).thenReturn(Optional.empty());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			movimientoService.registrarMovimiento(movimiento);
		});

		assertEquals("Cuenta no encontrada", exception.getMessage());
	}

	@Test
	void testObtenerMovimientosPorFechaYCuenta() {
		Movimiento m1 = new Movimiento();
		m1.setId(1L);
		m1.setNumeroCuenta("12345");
		m1.setFecha(LocalDateTime.now().minusDays(2));

		Movimiento m2 = new Movimiento();
		m2.setId(2L);
		m2.setNumeroCuenta("12345");
		m2.setFecha(LocalDateTime.now().minusDays(1));

		List<Movimiento> movimientos = Arrays.asList(m1, m2);

		Mockito.when(movimientoRepository.findByNumeroCuentaAndFechaBetween(
				Mockito.eq("12345"),
				Mockito.any(LocalDateTime.class),
				Mockito.any(LocalDateTime.class)
		)).thenReturn(movimientos);

		List<Movimiento> resultado = movimientoService.obtenerMovimientosPorFechaYCuenta(
				"12345",
				LocalDateTime.now().minusDays(3),
				LocalDateTime.now()
		);

		assertEquals(2, resultado.size());
	}

	@Transactional
	public Cuenta save(Cuenta cuenta) {
		return cuentaRepository.save(cuenta);
	}

	@Transactional
	public Cuenta update(Long id, Cuenta cuentaDetails) {
		Cuenta cuenta = cuentaRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

		cuenta.setNumeroCuenta(cuentaDetails.getNumeroCuenta());
		cuenta.setTipoCuenta(cuentaDetails.getTipoCuenta());
		cuenta.setSaldoInicial(cuentaDetails.getSaldoInicial());
		cuenta.setEstado(cuentaDetails.getEstado());
		cuenta.setClienteId(cuentaDetails.getClienteId());

		return cuentaRepository.save(cuenta);
	}

	@Transactional
	public void delete(Long id) {
		cuentaRepository.deleteById(id);
	}


}
