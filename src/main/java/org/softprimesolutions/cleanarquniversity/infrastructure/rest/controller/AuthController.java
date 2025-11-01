package org.softprimesolutions.cleanarquniversity.infrastructure.rest.controller;

import org.softprimesolutions.cleanarquniversity.infrastructure.rest.dto.AuthRequest;
import org.softprimesolutions.cleanarquniversity.infrastructure.rest.dto.AuthResponse;
import org.softprimesolutions.cleanarquniversity.infrastructure.security.JwtTokenUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador de autenticación
 * Maneja login y generación de tokens JWT
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtTokenUtil jwtTokenUtil;

    public AuthController(
            AuthenticationManager authenticationManager,
            UserDetailsService userDetailsService,
            JwtTokenUtil jwtTokenUtil) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtTokenUtil = jwtTokenUtil;
    }

    /**
     * Endpoint de login
     * POST /api/auth/login
     *
     * Body: { "username": "admin", "password": "admin123" }
     * Response: { "token": "eyJhbGciOiJIUzUxMiJ9...", "username": "admin", "roles": [...] }
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest) {
        try {
            // Autenticar usuario
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getUsername(),
                            authRequest.getPassword()
                    )
            );

            // Cargar detalles del usuario
            final UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getUsername());

            // Generar token JWT
            final String token = jwtTokenUtil.generateToken(userDetails);

            // Retornar respuesta
            return ResponseEntity.ok(new AuthResponse(
                    token,
                    userDetails.getUsername(),
                    userDetails.getAuthorities().stream()
                            .map(Object::toString)
                            .toList()
            ));

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401).build();
        }
    }

    /**
     * Endpoint de información del usuario actual
     * GET /api/auth/me
     * Header: Authorization: Bearer {token}
     */
    @GetMapping("/me")
    public ResponseEntity<UserInfo> getCurrentUser(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.substring(7); // Remover "Bearer "
            String username = jwtTokenUtil.extractUsername(token);
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            return ResponseEntity.ok(new UserInfo(
                    username,
                    userDetails.getAuthorities().stream()
                            .map(Object::toString)
                            .toList()
            ));
        } catch (Exception e) {
            return ResponseEntity.status(401).build();
        }
    }

    // DTOs internos
    public static class UserInfo {
        private String username;
        private java.util.List<String> roles;

        public UserInfo(String username, java.util.List<String> roles) {
            this.username = username;
            this.roles = roles;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public java.util.List<String> getRoles() {
            return roles;
        }

        public void setRoles(java.util.List<String> roles) {
            this.roles = roles;
        }
    }
}

