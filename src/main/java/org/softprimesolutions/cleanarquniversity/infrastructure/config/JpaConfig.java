package org.softprimesolutions.cleanarquniversity.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.Optional;

/**
 * Configuración optimizada de JPA y persistencia
 *
 * Características V2.0:
 * - JPA Auditing habilitado con AuditorAware
 * - Captura automática de usuario desde SecurityContext
 * - Transacciones optimizadas
 *
 * @author Clean Architecture University
 * @version 2.0 - Optimizado para Java 21
 */
@Configuration
@EnableJpaRepositories(basePackages = "org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository")
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
@EnableTransactionManagement
public class JpaConfig {

    /**
     * Proveedor de auditor que captura el usuario actual desde el contexto de seguridad
     * Usado por @CreatedBy y @LastModifiedBy
     */
    @Bean
    public AuditorAware<String> auditorProvider() {
        return new SpringSecurityAuditorAware();
    }

    /**
     * Implementación de AuditorAware que obtiene el usuario del SecurityContext
     */
    static class SpringSecurityAuditorAware implements AuditorAware<String> {

        @Override
        public Optional<String> getCurrentAuditor() {
            return Optional.ofNullable(SecurityContextHolder.getContext())
                    .map(context -> context.getAuthentication())
                    .filter(Authentication::isAuthenticated)
                    .map(Authentication::getName)
                    .or(() -> Optional.of("system")); // Usuario por defecto para operaciones del sistema
        }
    }
}

