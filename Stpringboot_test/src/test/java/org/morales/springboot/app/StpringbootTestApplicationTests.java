package org.morales.springboot.app;

import static org.morales.springboot.app.Datos.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.morales.springboot.app.exceptions.DineroInsuficioenteException;
import org.morales.springboot.app.models.Banco;
import org.morales.springboot.app.models.Cuenta;
import org.morales.springboot.app.repositories.BancoRepositrory;
import org.morales.springboot.app.repositories.CuentaRepository;
import org.morales.springboot.app.services.CuentaServiceImpl;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StpringbootTestApplicationTests {

	@Mock
	private CuentaRepository cuentaRepository;

	@Mock
	private BancoRepositrory bancoRepositrory;

	@InjectMocks
	private CuentaServiceImpl service;

	@BeforeEach
	void setUp() {

	}

	@Test
	void contextLoads() {

		when(cuentaRepository.findById(1L))
				.thenReturn(crearCuenta001());

		when(cuentaRepository.findById(2L))
				.thenReturn(crearCuenta002());

		when(bancoRepositrory.findById(1L))
				.thenReturn(crearBanco());

		BigDecimal saldoOrigen = service.revisarSaldo(1L);
		BigDecimal saldoDestino = service.revisarSaldo(2L);

		assertEquals("1000", saldoOrigen.toPlainString());
		assertEquals("2000", saldoDestino.toPlainString());

		service.transferir(1L, 2L,
				new BigDecimal("100"), 1L);

		saldoOrigen = service.revisarSaldo(1L);
		saldoDestino = service.revisarSaldo(2L);

		assertEquals("900", saldoOrigen.toPlainString());
		assertEquals("2100", saldoDestino.toPlainString());

		int total = service.revisarTotalTransferencia(1L);

		assertEquals(1, total);

		verify(cuentaRepository, times(3)).findById(1L);
		verify(cuentaRepository, times(3)).findById(2L);
		verify(cuentaRepository, times(2)).update(any(Cuenta.class));

		verify(bancoRepositrory, times(2)).findById(1L);
		verify(bancoRepositrory).update(any(Banco.class));

		verify(cuentaRepository, times(6)).findById(anyLong());
		verify(cuentaRepository, never()).findAll();
	}

	@Test
	void contextLoads2() {

		when(cuentaRepository.findById(1L))
				.thenReturn(crearCuenta001());

		when(cuentaRepository.findById(2L))
				.thenReturn(crearCuenta002());

		when(bancoRepositrory.findById(1L))
				.thenReturn(crearBanco());

		BigDecimal saldoOrigen = service.revisarSaldo(1L);
		BigDecimal saldoDestino = service.revisarSaldo(2L);

		assertEquals("1000", saldoOrigen.toPlainString());
		assertEquals("2000", saldoDestino.toPlainString());

		assertThrows(DineroInsuficioenteException.class, () -> {

			service.transferir(
					1L,
					2L,
					new BigDecimal("1200"),
					1L
			);
		});

		saldoOrigen = service.revisarSaldo(1L);
		saldoDestino = service.revisarSaldo(2L);

		assertEquals("1000", saldoOrigen.toPlainString());
		assertEquals("2000", saldoDestino.toPlainString());

		int total = service.revisarTotalTransferencia(1L);

		assertEquals(0, total);

		verify(cuentaRepository, times(3)).findById(1L);
		verify(cuentaRepository, times(2)).findById(2L);

		verify(cuentaRepository, never())
				.update(any(Cuenta.class));

		verify(bancoRepositrory, times(1))
				.findById(1L);

		verify(bancoRepositrory, never())
				.update(any(Banco.class));

		verify(cuentaRepository, times(5))
				.findById(anyLong());

		verify(cuentaRepository, never())
				.findAll();
	}

	@Test
	void contextLoads3() {

		when(cuentaRepository.findById(1L))
				.thenReturn(crearCuenta001());

		Cuenta cuenta1 = service.findByaId(1L);
		Cuenta cuenta2 = service.findByaId(1L);

		assertSame(cuenta1, cuenta2);

		assertTrue(cuenta1 == cuenta2);

		assertEquals("Andrés", cuenta1.getPersona());
		assertEquals("Andrés", cuenta2.getPersona());

		verify(cuentaRepository, times(2))
				.findById(1L);
	}
}