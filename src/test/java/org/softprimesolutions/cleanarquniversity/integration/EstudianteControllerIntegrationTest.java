package org.softprimesolutions.cleanarquniversity.integration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.softprimesolutions.cleanarquniversity.application.dto.command.CrearEstudianteCommand;
import org.softprimesolutions.cleanarquniversity.application.dto.response.EstudianteResponse;
import org.softprimesolutions.cleanarquniversity.infrastructure.rest.dto.AuthRequest;
import org.softprimesolutions.cleanarquniversity.infrastructure.rest.dto.AuthResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de integración para EstudianteController
 * Prueba el flujo completo con seguridad JWT
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class EstudianteControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    private String adminToken;

    @BeforeEach
    void setUp() {
        // Autenticar como admin para obtener token
        AuthRequest authRequest = new AuthRequest("admin", "admin123");
        ResponseEntity<AuthResponse> authResponse = restTemplate.postForEntity(
            "/api/auth/login",
            authRequest,
            AuthResponse.class
        );
        adminToken = authResponse.getBody().getToken();
    }

    @Test
    void deberiaRechazarCrearEstudianteSinToken() {
        // Arrange
        CrearEstudianteCommand command = crearComandoEstudiante();

        // Act
        ResponseEntity<EstudianteResponse> response = restTemplate.postForEntity(
            "/api/estudiantes",
            command,
            EstudianteResponse.class
        );

        // Assert
        assertEquals(HttpStatus.FORBIDDEN, response.getStatusCode());
    }

    @Test
    void deberiaCrearEstudianteConTokenValido() {
        // Arrange
        CrearEstudianteCommand command = crearComandoEstudiante();
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(adminToken);
        HttpEntity<CrearEstudianteCommand> request = new HttpEntity<>(command, headers);

        // Act
        ResponseEntity<EstudianteResponse> response = restTemplate.postForEntity(
            "/api/estudiantes",
            request,
            EstudianteResponse.class
        );

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getId());
        assertEquals("Juan", response.getBody().getNombre());
        assertEquals("Pérez", response.getBody().getApellido());
    }

    @Test
    void deberiaListarEstudiantesActivosConToken() {
        // Arrange
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(adminToken);
        HttpEntity<Void> request = new HttpEntity<>(headers);

        // Act
        ResponseEntity<EstudianteResponse[]> response = restTemplate.exchange(
            "/api/estudiantes",
            HttpMethod.GET,
            request,
            EstudianteResponse[].class
        );

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    // Helper method
    private CrearEstudianteCommand crearComandoEstudiante() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String dni = String.format("%08d", (int)(Math.random() * 100000000));

        return new CrearEstudianteCommand(
            "Juan",
            "Pérez",
            "D",
            dni,
            "juan.perez." + timestamp + "@example.com",
            LocalDate.of(2000, 1, 1)
        );
    }
}

