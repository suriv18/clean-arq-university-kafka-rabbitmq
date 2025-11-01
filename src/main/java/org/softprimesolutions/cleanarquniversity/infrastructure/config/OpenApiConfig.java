package org.softprimesolutions.cleanarquniversity.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuración de OpenAPI (Swagger) para la documentación de la API
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Clean Architecture University API")
                        .version("1.0.0")
                        .description("""
                                API REST para el sistema de gestión universitaria.
                                
                                Implementa los principios de Clean Architecture con:
                                - Separación de capas (Domain, Application, Infrastructure)
                                - Patrón CQRS (Commands y Queries)
                                - Domain-Driven Design (DDD)
                                - Aggregate Roots y Value Objects
                                
                                ## Funcionalidades Principales:
                                - Gestión de Estudiantes
                                - Gestión de Matrículas
                                - Gestión de Secciones y Cursos
                                - Gestión Académica
                                - Reportes y Estadísticas
                                
                                ## Migración Reciente:
                                Todos los IDs fueron migrados de Integer a Long para mejor compatibilidad con PostgreSQL.
                                """)
                        .contact(new Contact()
                                .name("Soft Prime Solutions")
                                .email("contact@softprimesolutions.org")
                                .url("https://softprimesolutions.org"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080/university-api")
                                .description("Servidor de Desarrollo"),
                        new Server()
                                .url("https://api.universidad.edu.pe/university-api")
                                .description("Servidor de Producción (Ejemplo)")
                ));
    }
}

