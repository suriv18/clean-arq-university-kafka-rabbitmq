package org.softprimesolutions.cleanarquniversity.infrastructure.config;

import org.softprimesolutions.cleanarquniversity.infrastructure.security.JwtRequestFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Configuración de seguridad con JWT
 * Implementa autenticación y autorización basada en tokens
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtRequestFilter jwtRequestFilter) throws Exception {
        // ============================================
        // MODO DESARROLLO - SEGURIDAD DESHABILITADA
        // ============================================
        // IMPORTANTE: Habilitar la seguridad antes de pasar a producción

        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // ✅ TODAS LAS RUTAS SON PÚBLICAS (sin autenticación)
                        .anyRequest().permitAll()
                );
                // Filtro JWT deshabilitado temporalmente
                // .addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();

        /* ============================================
         * 🔐 CONFIGURACIÓN DE SEGURIDAD ORIGINAL
         * ============================================
         * Descomenta este bloque y comenta el de arriba para habilitar la seguridad
         *
        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // Rutas públicas (sin autenticación)
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/actuator/health").permitAll()
                        .requestMatchers("/swagger-ui/**", "/api-docs/**", "/swagger-ui.html").permitAll()

                        // Endpoints de estudiantes - requieren autenticación
                        .requestMatchers(HttpMethod.POST, "/api/estudiantes").hasAnyRole("ADMIN", "SECRETARIA")
                        .requestMatchers(HttpMethod.GET, "/api/estudiantes/**").hasAnyRole("ADMIN", "SECRETARIA", "PROFESOR")
                        .requestMatchers(HttpMethod.PUT, "/api/estudiantes/**").hasAnyRole("ADMIN", "SECRETARIA")

                        // Endpoints de matrículas - requieren autenticación
                        .requestMatchers(HttpMethod.POST, "/api/matriculas/**").hasAnyRole("ADMIN", "SECRETARIA")
                        .requestMatchers(HttpMethod.GET, "/api/matriculas/**").hasAnyRole("ADMIN", "SECRETARIA", "PROFESOR", "ESTUDIANTE")

                        // Todos los demás endpoints requieren autenticación
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
        */
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}

