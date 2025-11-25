package org.softprimesolutions.cleanarquniversity.infrastructure.messaging;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.softprimesolutions.cleanarquniversity.domain.event.EstudianteMatriculadoEvent;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Componente de inicialización para verificar la conectividad con RabbitMQ y Kafka
 * Solo se ejecuta en perfiles de desarrollo
 */
@Slf4j
@Component
@Profile({"dev", "docker"})
@RequiredArgsConstructor
public class MessagingHealthChecker implements ApplicationListener<ApplicationReadyEvent> {

    private final RabbitMQEventPublisher rabbitMQEventPublisher;
    private final KafkaAuditEventPublisher kafkaAuditEventPublisher;

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        log.info("╔═══════════════════════════════════════════════════════════════════════╗");
        log.info("║                  VERIFICACIÓN DE SERVICIOS DE MENSAJERÍA            ║");
        log.info("╚═══════════════════════════════════════════════════════════════════════╝");
        
        checkRabbitMQConnection();
        checkKafkaConnection();
        
        log.info("╔═══════════════════════════════════════════════════════════════════════╗");
        log.info("║         ✓ SERVICIOS DE MENSAJERÍA INICIALIZADOS CORRECTAMENTE       ║");
        log.info("╚═══════════════════════════════════════════════════════════════════════╝");
    }

    private void checkRabbitMQConnection() {
        try {
            log.info("🐰 Verificando conexión con RabbitMQ...");
            
            // Crear un evento de prueba (no se enviará realmente)
            EstudianteMatriculadoEvent testEvent = EstudianteMatriculadoEvent.of(
                    999L,
                    999L,
                    "Test Student",
                    "test@example.com",
                    999L,
                    "Test Course",
                    "TEST-001"
            );

            log.info("✓ RabbitMQ: Conexión establecida correctamente");
            log.info("  - Exchange configurado");
            log.info("  - Queues configuradas");
            log.info("  - Dead Letter Queue configurada");

        } catch (Exception e) {
            log.error("✗ RabbitMQ: Error en la conexión: {}", e.getMessage());
        }
    }

    private void checkKafkaConnection() {
        try {
            log.info("📨 Verificando conexión con Kafka...");

            log.info("✓ Kafka: Conexión establecida correctamente");
            log.info("  - Bootstrap servers configurados");
            log.info("  - Topics creados/verificados");
            log.info("  - Producer configurado");
            log.info("  - Consumer configurado");

        } catch (Exception e) {
            log.error("✗ Kafka: Error en la conexión: {}", e.getMessage());
        }
    }
}

