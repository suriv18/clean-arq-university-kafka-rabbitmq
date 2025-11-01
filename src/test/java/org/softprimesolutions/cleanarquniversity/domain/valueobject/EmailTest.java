package org.softprimesolutions.cleanarquniversity.domain.valueobject;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitarios para EmailValue Object
 */
class EmailTest {

    @Test
    void deberiaCrearEmailValido() {
        // Arrange & Act
        Email email = new Email("test@example.com");

        // Assert
        assertNotNull(email);
        assertEquals("test@example.com", email.getValue());
    }

    @Test
    void deberiaConvertirEmailAMinusculas() {
        // Arrange & Act
        Email email = new Email("Test@EXAMPLE.COM");

        // Assert
        assertEquals("test@example.com", email.getValue());
    }

    @Test
    void deberiaLanzarExcepcionSiEmailEsNulo() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Email(null)
        );

        assertTrue(exception.getMessage().contains("no puede ser nulo o vacío"));
    }

    @Test
    void deberiaLanzarExcepcionSiEmailEsVacio() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Email("")
        );

        assertTrue(exception.getMessage().contains("no puede ser nulo o vacío"));
    }

    @Test
    void deberiaLanzarExcepcionSiFormatoEmailInvalido() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Email("invalido"));
        assertThrows(IllegalArgumentException.class, () -> new Email("@example.com"));
        assertThrows(IllegalArgumentException.class, () -> new Email("test@"));
        assertThrows(IllegalArgumentException.class, () -> new Email("test@.com"));
    }

    @Test
    void deberiaLanzarExcepcionSiEmailMuyLargo() {
        // Arrange
        String emailLargo = "a".repeat(90) + "@example.com"; // > 100 caracteres

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Email(emailLargo));
    }

    @Test
    void deberianSerIgualesDosEmailsConMismoValor() {
        // Arrange
        Email email1 = new Email("test@example.com");
        Email email2 = new Email("TEST@EXAMPLE.COM");

        // Act & Assert
        assertEquals(email1, email2);
        assertEquals(email1.hashCode(), email2.hashCode());
    }

    @Test
    void toStringShouldReturnEmailValue() {
        // Arrange
        Email email = new Email("test@example.com");

        // Act & Assert
        assertEquals("test@example.com", email.toString());
    }
}

