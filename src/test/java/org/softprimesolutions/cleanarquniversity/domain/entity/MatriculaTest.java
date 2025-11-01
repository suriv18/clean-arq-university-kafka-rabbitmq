package org.softprimesolutions.cleanarquniversity.domain.entity;

import org.junit.jupiter.api.Test;
import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Dinero;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitarios para entidad Matricula (Aggregate Root)
 */
class MatriculaTest {

    @Test
    void deberiaCrearMatriculaValida() {
        // Arrange
        Long estudianteId = 1L;
        Long seccionId = 1L;
        Dinero costo = new Dinero(500.00);

        // Act
        Matricula matricula = Matricula.crear(estudianteId, seccionId, costo);

        // Assert
        assertNotNull(matricula);
        assertEquals(estudianteId, matricula.getEstudianteId());
        assertEquals(seccionId, matricula.getSeccionId());
        assertEquals(costo, matricula.getCosto());
        assertEquals(Matricula.EstadoMatricula.PENDIENTE, matricula.getEstado());
    }

    @Test
    void deberiaRegistrarPago() {
        // Arrange
        Matricula matricula = crearMatriculaTest();
        Dinero montoPago = new Dinero(500.00);

        // Act
        Pago pago = matricula.registrarPago(montoPago, "Efectivo");

        // Assert
        assertNotNull(pago);
        assertEquals(montoPago, pago.getMonto());
        assertEquals(1, matricula.getPagos().size());
    }

    @Test
    void deberiaCambiarEstadoAPagadoCuandoSeCompletaElPago() {
        // Arrange
        Matricula matricula = crearMatriculaTest();
        Dinero costo = new Dinero(500.00);

        // Act
        matricula.registrarPago(costo, "Efectivo");

        // Assert
        assertEquals(Matricula.EstadoMatricula.PAGADO, matricula.getEstado());
    }

    @Test
    void deberiaCalcularTotalPagadoCorrectamente() {
        // Arrange
        Matricula matricula = crearMatriculaTest();

        // Act
        matricula.registrarPago(new Dinero(200.00), "Efectivo");
        matricula.registrarPago(new Dinero(300.00), "Tarjeta");
        Dinero totalPagado = matricula.calcularTotalPagado();

        // Assert
        assertEquals(new BigDecimal("500.00"), totalPagado.getMonto());
    }

    @Test
    void deberiaCalcularSaldoPendiente() {
        // Arrange
        Matricula matricula = crearMatriculaTest();
        matricula.registrarPago(new Dinero(200.00), "Efectivo");

        // Act
        Dinero saldo = matricula.calcularSaldoPendiente();

        // Assert
        assertEquals(new BigDecimal("300.00"), saldo.getMonto());
    }

    @Test
    void deberiaCrearCalificacionSiEstaPagada() {
        // Arrange
        Matricula matricula = crearMatriculaTest();
        matricula.registrarPago(new Dinero(500.00), "Efectivo");

        // Act
        Calificacion calificacion = matricula.crearCalificacion();

        // Assert
        assertNotNull(calificacion);
        assertTrue(matricula.getCalificacion().isPresent());
    }

    @Test
    void noDeberiaCrearCalificacionSiNoEstaPagada() {
        // Arrange
        Matricula matricula = crearMatriculaTest();

        // Act & Assert
        assertThrows(BusinessRuleException.class, () -> matricula.crearCalificacion());
    }

    @Test
    void deberiaCompletarMatricula() {
        // Arrange
        Matricula matricula = crearMatriculaTest();
        matricula.registrarPago(new Dinero(500.00), "Efectivo");
        Calificacion calificacion = matricula.crearCalificacion();
        calificacion.registrarNota(new BigDecimal("15.00"));

        // Act
        matricula.completar();

        // Assert
        assertEquals(Matricula.EstadoMatricula.COMPLETADO, matricula.getEstado());
    }

    @Test
    void noDeberiaCompletarSiNoTieneCalificacion() {
        // Arrange
        Matricula matricula = crearMatriculaTest();
        matricula.registrarPago(new Dinero(500.00), "Efectivo");

        // Act & Assert
        assertThrows(BusinessRuleException.class, () -> matricula.completar());
    }

    @Test
    void deberiaAnularMatricula() {
        // Arrange
        Matricula matricula = crearMatriculaTest();

        // Act
        matricula.anular();

        // Assert
        assertEquals(Matricula.EstadoMatricula.ANULADO, matricula.getEstado());
        assertFalse(matricula.estaActiva());
    }

    @Test
    void noDeberiaAnularMatriculaCompletada() {
        // Arrange
        Matricula matricula = crearMatriculaTest();
        matricula.registrarPago(new Dinero(500.00), "Efectivo");
        Calificacion calificacion = matricula.crearCalificacion();
        calificacion.registrarNota(new BigDecimal("15.00"));
        matricula.completar();

        // Act & Assert
        assertThrows(BusinessRuleException.class, () -> matricula.anular());
    }

    @Test
    void noDeberiaRegistrarPagoEnMatriculaAnulada() {
        // Arrange
        Matricula matricula = crearMatriculaTest();
        matricula.anular();

        // Act & Assert
        assertThrows(BusinessRuleException.class, () ->
            matricula.registrarPago(new Dinero(100.00), "Efectivo")
        );
    }

    @Test
    void deberiaVerificarSiEstaPagada() {
        // Arrange
        Matricula matricula = crearMatriculaTest();

        // Assert - No pagada
        assertFalse(matricula.estaPagada());

        // Act - Registrar pago
        matricula.registrarPago(new Dinero(500.00), "Efectivo");

        // Assert - Pagada
        assertTrue(matricula.estaPagada());
    }

    @Test
    void deberiaVerificarSiEstaActiva() {
        // Arrange
        Matricula matricula = crearMatriculaTest();

        // Assert - Activa
        assertTrue(matricula.estaActiva());

        // Act - Anular
        matricula.anular();

        // Assert - No activa
        assertFalse(matricula.estaActiva());
    }

    @Test
    void deberiaLanzarExcepcionSiEstudianteIdEsNulo() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () ->
            Matricula.crear(null, 1L, new Dinero(500.00))
        );
    }

    @Test
    void deberiaLanzarExcepcionSiSeccionIdEsNulo() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () ->
            Matricula.crear(1L, null, new Dinero(500.00))
        );
    }

    @Test
    void deberiaLanzarExcepcionSiCostoEsNulo() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () ->
            Matricula.crear(1L, 1L, null)
        );
    }

    // Helper method
    private Matricula crearMatriculaTest() {
        return Matricula.crear(1L, 1L, new Dinero(500.00));
    }
}

