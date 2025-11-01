package org.softprimesolutions.cleanarquniversity.domain.entity;

import org.junit.jupiter.api.Test;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.DocumentoIdentidad;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Email;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitarios para entidad Estudiante
 */
class EstudianteTest {

    @Test
    void deberiaCrearEstudianteValido() {
        // Arrange
        DocumentoIdentidad dni = new DocumentoIdentidad("DNI", "12345678");
        Email email = new Email("test@example.com");
        LocalDate fechaNacimiento = LocalDate.of(2000, 1, 1);

        // Act
        Estudiante estudiante = Estudiante.crear(
                "Juan",
                "Pérez",
                dni,
                email,
                fechaNacimiento
        );

        // Assert
        assertNotNull(estudiante);
        assertEquals("Juan", estudiante.getNombre());
        assertEquals("Pérez", estudiante.getApellido());
        assertEquals(dni, estudiante.getDocumentoIdentidad());
        assertEquals(email, estudiante.getEmail());
        assertTrue(estudiante.isActivo());
    }

    @Test
    void deberiaCalcularEdadCorrectamente() {
        // Arrange
        LocalDate fechaNacimiento = LocalDate.now().minusYears(25);
        Estudiante estudiante = crearEstudianteTest(fechaNacimiento);

        // Act
        int edad = estudiante.calcularEdad();

        // Assert
        assertEquals(25, edad);
    }

    @Test
    void deberiaObtenerNombreCompleto() {
        // Arrange
        Estudiante estudiante = crearEstudianteTest(LocalDate.of(2000, 1, 1));

        // Act
        String nombreCompleto = estudiante.getNombreCompleto();

        // Assert
        assertEquals("Juan Pérez", nombreCompleto);
    }

    @Test
    void deberiaDesactivarEstudiante() {
        // Arrange
        Estudiante estudiante = crearEstudianteTest(LocalDate.of(2000, 1, 1));

        // Act
        estudiante.desactivar();

        // Assert
        assertFalse(estudiante.isActivo());
    }

    @Test
    void deberiaActivarEstudiante() {
        // Arrange
        Estudiante estudiante = crearEstudianteTest(LocalDate.of(2000, 1, 1));
        estudiante.desactivar();

        // Act
        estudiante.activar();

        // Assert
        assertTrue(estudiante.isActivo());
    }

    @Test
    void deberiaLanzarExcepcionSiNombreEsNulo() {
        // Arrange
        DocumentoIdentidad dni = new DocumentoIdentidad("DNI", "12345678");
        Email email = new Email("test@example.com");

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () ->
                Estudiante.crear(null, "Pérez", dni, email, LocalDate.of(2000, 1, 1))
        );
    }

    @Test
    void deberiaLanzarExcepcionSiEdadMenorA15() {
        // Arrange
        DocumentoIdentidad dni = new DocumentoIdentidad("DNI", "12345678");
        Email email = new Email("test@example.com");
        LocalDate fechaNacimiento = LocalDate.now().minusYears(10); // 10 años

        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Estudiante.crear("Juan", "Pérez", dni, email, fechaNacimiento)
        );

        assertTrue(exception.getMessage().contains("al menos 15 años"));
    }

    @Test
    void deberiaLanzarExcepcionSiEdadMayorA80() {
        // Arrange
        DocumentoIdentidad dni = new DocumentoIdentidad("DNI", "12345678");
        Email email = new Email("test@example.com");
        LocalDate fechaNacimiento = LocalDate.now().minusYears(85); // 85 años

        // Act & Assert
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Estudiante.crear("Juan", "Pérez", dni, email, fechaNacimiento)
        );

        assertTrue(exception.getMessage().contains("no puede ser mayor a 80 años"));
    }

    // Helper method
    private Estudiante crearEstudianteTest(LocalDate fechaNacimiento) {
        DocumentoIdentidad dni = new DocumentoIdentidad("DNI", "12345678");
        Email email = new Email("test@example.com");
        return Estudiante.crear("Juan", "Pérez", dni, email, fechaNacimiento);
    }
}

