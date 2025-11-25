package org.softprimesolutions.cleanarquniversity.infrastructure.messaging;

import org.junit.jupiter.api.Test;
import org.softprimesolutions.cleanarquniversity.domain.event.EstudianteMatriculadoEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Test de integración para verificar el sistema de mensajería
 * Este test verifica que los publishers y consumers están correctamente configurados
 */
@SpringBootTest
@ActiveProfiles("test")
class MessagingIntegrationTest {

    @Autowired(required = false)
    private RabbitMQEventPublisher rabbitMQEventPublisher;

    @Autowired(required = false)
    private KafkaAuditEventPublisher kafkaAuditEventPublisher;

    @Test
    void contextLoads() {
        // Verifica que el contexto de Spring se carga correctamente
        assertNotNull(rabbitMQEventPublisher, "RabbitMQ Publisher debe estar configurado");
        assertNotNull(kafkaAuditEventPublisher, "Kafka Publisher debe estar configurado");
    }

    @Test
    void testEventCreation() {
        // Verifica que se puede crear un evento correctamente
        EstudianteMatriculadoEvent event = EstudianteMatriculadoEvent.of(
                1L,
                1L,
                "Juan Pérez",
                "juan.perez@test.com",
                1L,
                "Matemáticas I",
                "MAT-001"
        );

        assertNotNull(event.getEventId());
        assertNotNull(event.getOccurredOn());
        assertNotNull(event.getEventType());
    }
}

