package org.softprimesolutions.cleanarquniversity.integration;

import org.junit.jupiter.api.Test;
import org.softprimesolutions.cleanarquniversity.infrastructure.rest.dto.AuthRequest;
import org.softprimesolutions.cleanarquniversity.infrastructure.rest.dto.AuthResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de integración para AuthController
 * Prueba el flujo completo de autenticación JWT
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class AuthControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void deberiaAutenticarUsuarioAdminCorrectamente() {
        // Arrange
        AuthRequest request = new AuthRequest("admin", "admin123");

        // Act
        ResponseEntity<AuthResponse> response = restTemplate.postForEntity(
            "/api/auth/login",
            request,
            AuthResponse.class
        );

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getToken());
        assertEquals("admin", response.getBody().getUsername());
        assertTrue(response.getBody().getRoles().contains("ROLE_ADMIN"));
    }

    @Test
    void deberiaAutenticarUsuarioEstudianteCorrectamente() {
        // Arrange
        AuthRequest request = new AuthRequest("estudiante", "estudiante123");

        // Act
        ResponseEntity<AuthResponse> response = restTemplate.postForEntity(
            "/api/auth/login",
            request,
            AuthResponse.class
        );

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getToken());
        assertEquals("estudiante", response.getBody().getUsername());
        assertTrue(response.getBody().getRoles().contains("ROLE_ESTUDIANTE"));
    }

    @Test
    void deberiaAutenticarUsuarioProfesorCorrectamente() {
        // Arrange
        AuthRequest request = new AuthRequest("profesor", "profesor123");

        // Act
        ResponseEntity<AuthResponse> response = restTemplate.postForEntity(
            "/api/auth/login",
            request,
            AuthResponse.class
        );

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getToken());
        assertEquals("profesor", response.getBody().getUsername());
        assertTrue(response.getBody().getRoles().contains("ROLE_PROFESOR"));
    }

    @Test
    void deberiaRechazarCredencialesInvalidas() {
        // Arrange
        AuthRequest request = new AuthRequest("admin", "wrongpassword");

        // Act
        ResponseEntity<AuthResponse> response = restTemplate.postForEntity(
            "/api/auth/login",
            request,
            AuthResponse.class
        );

        // Assert
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void deberiaRechazarUsuarioInexistente() {
        // Arrange
        AuthRequest request = new AuthRequest("noexiste", "password123");

        // Act
        ResponseEntity<AuthResponse> response = restTemplate.postForEntity(
            "/api/auth/login",
            request,
            AuthResponse.class
        );

        // Assert
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void deberiaRechazarRequestSinPassword() {
        // Arrange
        AuthRequest request = new AuthRequest("admin", "");

        // Act
        ResponseEntity<AuthResponse> response = restTemplate.postForEntity(
            "/api/auth/login",
            request,
            AuthResponse.class
        );

        // Assert
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void deberiaRechazarRequestSinUsername() {
        // Arrange
        AuthRequest request = new AuthRequest("", "admin123");

        // Act
        ResponseEntity<AuthResponse> response = restTemplate.postForEntity(
            "/api/auth/login",
            request,
            AuthResponse.class
        );

        // Assert
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    void elTokenDeberiaContenerRolesDelUsuario() {
        // Arrange
        AuthRequest request = new AuthRequest("admin", "admin123");

        // Act
        ResponseEntity<AuthResponse> response = restTemplate.postForEntity(
            "/api/auth/login",
            request,
            AuthResponse.class
        );

        // Assert
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getRoles());
        assertTrue(response.getBody().getRoles().size() >= 2); // Debe tener al menos ADMIN y USER
        assertTrue(response.getBody().getRoles().contains("ROLE_ADMIN"));
        assertTrue(response.getBody().getRoles().contains("ROLE_USER"));
    }
}

