package org.softprimesolutions.cleanarquniversity.domain.valueobject;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitarios para Dinero Value Object
 */
class DineroTest {

    @Test
    void deberiaCrearDineroValido() {
        // Arrange & Act
        Dinero dinero = new Dinero(BigDecimal.valueOf(100.50));

        // Assert
        assertNotNull(dinero);
        assertEquals(new BigDecimal("100.50"), dinero.getMonto());
        assertEquals("PEN", dinero.getMoneda());
    }

    @Test
    void deberiaCrearDineroConDouble() {
        // Arrange & Act
        Dinero dinero = new Dinero(50.75);

        // Assert
        assertEquals(new BigDecimal("50.75"), dinero.getMonto());
    }

    @Test
    void deberiaCrearDineroCero() {
        // Arrange & Act
        Dinero dinero = Dinero.cero();

        // Assert
        assertTrue(dinero.esCero());
        assertEquals(BigDecimal.ZERO.setScale(2), dinero.getMonto());
    }

    @Test
    void deberiaLanzarExcepcionSiMontoEsNegativo() {
        // Act & Assert
        assertThrows(
            IllegalArgumentException.class,
            () -> new Dinero(BigDecimal.valueOf(-10.00))
        );
    }

    @Test
    void deberiaSumarDineroCorrectamente() {
        // Arrange
        Dinero dinero1 = new Dinero(100.00);
        Dinero dinero2 = new Dinero(50.50);

        // Act
        Dinero resultado = dinero1.sumar(dinero2);

        // Assert
        assertEquals(new BigDecimal("150.50"), resultado.getMonto());
    }

    @Test
    void deberiaRestarDineroCorrectamente() {
        // Arrange
        Dinero dinero1 = new Dinero(100.00);
        Dinero dinero2 = new Dinero(30.00);

        // Act
        Dinero resultado = dinero1.restar(dinero2);

        // Assert
        assertEquals(new BigDecimal("70.00"), resultado.getMonto());
    }

    @Test
    void deberiaLanzarExcepcionSiRestaResultaNegativo() {
        // Arrange
        Dinero dinero1 = new Dinero(50.00);
        Dinero dinero2 = new Dinero(100.00);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> dinero1.restar(dinero2));
    }

    @Test
    void deberiaMultiplicarDinero() {
        // Arrange
        Dinero dinero = new Dinero(10.00);

        // Act
        Dinero resultado = dinero.multiplicar(BigDecimal.valueOf(3));

        // Assert
        assertEquals(new BigDecimal("30.00"), resultado.getMonto());
    }

    @Test
    void deberiaCompararDineroMayorQue() {
        // Arrange
        Dinero mayor = new Dinero(100.00);
        Dinero menor = new Dinero(50.00);

        // Act & Assert
        assertTrue(mayor.esMayorQue(menor));
        assertFalse(menor.esMayorQue(mayor));
    }

    @Test
    void deberiaCompararDineroMenorQue() {
        // Arrange
        Dinero mayor = new Dinero(100.00);
        Dinero menor = new Dinero(50.00);

        // Act & Assert
        assertTrue(menor.esMenorQue(mayor));
        assertFalse(mayor.esMenorQue(menor));
    }

    @Test
    void deberiaCompararDineroIgual() {
        // Arrange
        Dinero dinero1 = new Dinero(100.00);
        Dinero dinero2 = new Dinero(100.00);
        Dinero dinero3 = new Dinero(50.00);

        // Act & Assert
        assertTrue(dinero1.esMayorOIgualQue(dinero2));
        assertTrue(dinero1.esMayorOIgualQue(dinero3));
    }

    @Test
    void deberiaValidarDineroCero() {
        // Arrange
        Dinero cero = Dinero.cero();
        Dinero noCero = new Dinero(10.00);

        // Act & Assert
        assertTrue(cero.esCero());
        assertFalse(noCero.esCero());
    }

    @Test
    void deberiaSerIgualConMismoMonto() {
        // Arrange
        Dinero dinero1 = new Dinero(100.00);
        Dinero dinero2 = new Dinero(100.00);

        // Act & Assert
        assertEquals(dinero1, dinero2);
        assertEquals(dinero1.hashCode(), dinero2.hashCode());
    }
}

