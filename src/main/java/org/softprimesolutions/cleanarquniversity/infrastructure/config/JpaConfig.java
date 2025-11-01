package org.softprimesolutions.cleanarquniversity.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Configuración de JPA y persistencia
 */
@Configuration
@EnableJpaRepositories(basePackages = "org.softprimesolutions.cleanarquniversity.infrastructure.persistence.repository")
@EnableJpaAuditing
@EnableTransactionManagement
public class JpaConfig {
    // Configuración adicional si es necesaria
}

