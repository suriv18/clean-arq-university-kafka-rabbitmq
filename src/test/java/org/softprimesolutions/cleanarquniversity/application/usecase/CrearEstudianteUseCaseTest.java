package org.softprimesolutions.cleanarquniversity.application.usecase;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearEstudianteCommand;
import org.softprimesolutions.cleanarquniversity.application.service.EstudianteApplicationService;
import org.softprimesolutions.cleanarquniversity.domain.entity.Estudiante;
import org.softprimesolutions.cleanarquniversity.domain.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.domain.repository.EstudianteRepository;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.DocumentoIdentidad;
import org.softprimesolutions.cleanarquniversity.domain.valueobject.Email;
import org.softprimesolutions.cleanarquniversity.shared.event.DomainEventPublisher;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para EstudianteApplicationService
 * Testea específicamente el Use Case CrearEstudianteUseCase
 * Usa Mockito para mockear dependencias
 */
@ExtendWith(MockitoExtension.class)
class CrearEstudianteUseCaseTest {

    @Mock
    private EstudianteRepository estudianteRepository;

    @Mock
    private DomainEventPublisher eventPublisher;

    private EstudianteApplicationService applicationService;

    @BeforeEach
    void setUp() {
        applicationService = new EstudianteApplicationService(estudianteRepository, eventPublisher);
    }

    @Test
    void deberiaCrearEstudianteExitosamente() {
        // Arrange
        CrearEstudianteCommand command = new CrearEstudianteCommand(
            "Juan",
            "Pérez",
            "D",
            "12345678",
            "juan.perez@example.com",
            LocalDate.of(2000, 1, 1)
        );

        when(estudianteRepository.existePorDocumentoIdentidad(any(DocumentoIdentidad.class)))
            .thenReturn(false);
        when(estudianteRepository.existePorEmail(any(Email.class)))
            .thenReturn(false);

        Estudiante estudianteMock = Estudiante.crear(
            "Juan",
            "Pérez",
            new DocumentoIdentidad("DNI", "12345678"),
            new Email("juan.perez@example.com"),
            LocalDate.of(2000, 1, 1)
        );
        estudianteMock.setId(1L);

        when(estudianteRepository.guardar(any(Estudiante.class)))
            .thenReturn(estudianteMock);

        // Act
        Estudiante resultado = applicationService.ejecutar(command);

        // Assert
        assertNotNull(resultado);
        assertEquals("Juan", resultado.getNombre());
        assertEquals("Pérez", resultado.getApellido());

        verify(estudianteRepository, times(1)).existePorDocumentoIdentidad(any());
        verify(estudianteRepository, times(1)).existePorEmail(any());
        verify(estudianteRepository, times(1)).guardar(any());
        verify(eventPublisher, times(1)).publish(any());
    }

    @Test
    void deberiaLanzarExcepcionSiDocumentoYaExiste() {
        // Arrange
        CrearEstudianteCommand command = new CrearEstudianteCommand(
            "Juan",
            "Pérez",
            "DNI",
            "12345678",
            "juan.perez@example.com",
            LocalDate.of(2000, 1, 1)
        );

        when(estudianteRepository.existePorDocumentoIdentidad(any(DocumentoIdentidad.class)))
            .thenReturn(true);

        // Act & Assert
        BusinessRuleException exception = assertThrows(
            BusinessRuleException.class,
            () -> applicationService.ejecutar(command)
        );

        assertTrue(exception.getMessage().contains("Ya existe un estudiante con el documento"));
        verify(estudianteRepository, times(1)).existePorDocumentoIdentidad(any());
        verify(estudianteRepository, never()).guardar(any());
        verify(eventPublisher, never()).publish(any());
    }

    @Test
    void deberiaLanzarExcepcionSiEmailYaExiste() {
        // Arrange
        CrearEstudianteCommand command = new CrearEstudianteCommand(
            "Juan",
            "Pérez",
            "DNI",
            "12345678",
            "juan.perez@example.com",
            LocalDate.of(2000, 1, 1)
        );

        when(estudianteRepository.existePorDocumentoIdentidad(any(DocumentoIdentidad.class)))
            .thenReturn(false);
        when(estudianteRepository.existePorEmail(any(Email.class)))
            .thenReturn(true);

        // Act & Assert
        BusinessRuleException exception = assertThrows(
            BusinessRuleException.class,
            () -> applicationService.ejecutar(command)
        );

        assertTrue(exception.getMessage().contains("Ya existe un estudiante con el email"));
        verify(estudianteRepository, times(1)).existePorEmail(any());
        verify(estudianteRepository, never()).guardar(any());
        verify(eventPublisher, never()).publish(any());
    }
}

