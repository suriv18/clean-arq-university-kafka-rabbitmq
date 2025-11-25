package org.softprimesolutions.cleanarquniversity.infrastructure.messaging;

import lombok.extern.slf4j.Slf4j;
import org.softprimesolutions.cleanarquniversity.application.port.out.AuditEventPort;
import org.softprimesolutions.cleanarquniversity.domain.event.DomainEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * Adaptador optimizado para enviar eventos de auditoría a Kafka
 *
 * Características:
 * - Implementa AuditEventPort siguiendo Clean Architecture
 * - Envío asíncrono con CompletableFuture y callbacks
 * - Particionamiento inteligente por aggregate ID para mantener orden
 * - Exactly-once semantics con idempotencia
 * - Logging estructurado para troubleshooting
 * - Manejo de errores robusto sin afectar flujo principal
 * - Soporte para envío síncrono cuando es crítico
 *
 * @author Clean Architecture University
 * @version 2.0 - Optimizado para Java 21 y Spring Boot 3.5.7
 */
@Slf4j
@Component
public class KafkaAuditEventPublisher implements AuditEventPort {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final io.github.resilience4j.circuitbreaker.CircuitBreaker circuitBreaker;
    private final io.github.resilience4j.retry.Retry retry;

    @Value("${kafka.topic.audit}")
    private String auditTopic;

    public KafkaAuditEventPublisher(
            KafkaTemplate<String, Object> kafkaTemplate,
            io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry circuitBreakerRegistry,
            io.github.resilience4j.retry.RetryRegistry retryRegistry) {
        this.kafkaTemplate = kafkaTemplate;
        this.circuitBreaker = circuitBreakerRegistry.circuitBreaker("kafka");
        this.retry = retryRegistry.retry("messaging");

        // Log eventos del circuit breaker
        this.circuitBreaker.getEventPublisher()
                .onStateTransition(event -> log.warn("⚡ Kafka Circuit Breaker cambió de estado: {}", event))
                .onError(event -> log.error("❌ Kafka Circuit Breaker detectó error: {}", event.getThrowable().getMessage()));
    }

    @Override
    public void sendAuditEvent(DomainEvent event) {
        sendAuditEvent(auditTopic, event);
    }

    @Override
    public void sendAuditEvent(String topic, DomainEvent event) {
        if (event == null) {
            log.warn("Intento de enviar evento nulo a Kafka - ignorado");
            return;
        }

        try {
            log.info("┌─────────────────────────────────────────────────────────────┐");
            log.info("│ ENVIANDO EVENTO DE AUDITORÍA A KAFKA                       │");
            log.info("├─────────────────────────────────────────────────────────────┤");
            log.info("│ Topic: {}", topic);
            log.info("│ Event Type: {}", event.getEventType());
            log.info("│ Event ID: {}", event.getEventId());
            log.info("│ Aggregate ID: {}", event.getAggregateId());
            log.info("│ Version: {}", event.getVersion());
            log.info("└─────────────────────────────────────────────────────────────┘");

            // Usar el aggregateId como key para garantizar orden de eventos
            // Todos los eventos de la misma entidad irán a la misma partición
            String key = event.getAggregateId() != null
                    ? event.getAggregateId().toString()
                    : event.getEventId();

            long startTime = System.currentTimeMillis();

            CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(topic, key, event);

            // Configurar callback para manejar resultado
            future.whenComplete((result, ex) -> {
                long duration = System.currentTimeMillis() - startTime;

                if (ex == null) {
                    var metadata = result.getRecordMetadata();

                    log.info("┌─────────────────────────────────────────────────────────────┐");
                    log.info("│ ✓ EVENTO ENVIADO EXITOSAMENTE A KAFKA                      │");
                    log.info("├─────────────────────────────────────────────────────────────┤");
                    log.info("│ Event Type: {}", event.getEventType());
                    log.info("│ Topic: {}", metadata.topic());
                    log.info("│ Partition: {}", metadata.partition());
                    log.info("│ Offset: {}", metadata.offset());
                    log.info("│ Timestamp: {}", metadata.timestamp());
                    log.info("│ Key: {}", key);
                    log.info("│ Duration: {} ms", duration);
                    log.info("└─────────────────────────────────────────────────────────────┘");

                } else {
                    log.error("┌─────────────────────────────────────────────────────────────┐");
                    log.error("│ ✗ ERROR AL ENVIAR EVENTO A KAFKA                           │");
                    log.error("├─────────────────────────────────────────────────────────────┤");
                    log.error("│ Event Type: {}", event.getEventType());
                    log.error("│ Event ID: {}", event.getEventId());
                    log.error("│ Topic: {}", topic);
                    log.error("│ Error: {}", ex.getMessage());
                    log.error("│ Duration: {} ms", duration);
                    log.error("└─────────────────────────────────────────────────────────────┘", ex);

                    // Aquí podrías implementar lógica de compensación
                    // Por ejemplo: guardar en una cola de respaldo, enviar alerta, etc.
                }
            });

            // Opcional: Esperar confirmación (blocking) si es crítico
            // SendResult<String, Object> result = future.get(5, TimeUnit.SECONDS);

        } catch (Exception e) {
            log.error("┌─────────────────────────────────────────────────────────────┐");
            log.error("│ ✗ ERROR INESPERADO AL ENVIAR EVENTO A KAFKA                │");
            log.error("├─────────────────────────────────────────────────────────────┤");
            log.error("│ Event Type: {}", event.getEventType());
            log.error("│ Event ID: {}", event.getEventId());
            log.error("│ Topic: {}", topic);
            log.error("│ Error: {}", e.getMessage());
            log.error("└─────────────────────────────────────────────────────────────┘", e);

            // No lanzamos excepción para no afectar el flujo principal de negocio
            // La auditoría es importante pero no debe romper transacciones
        }
    }

    /**
     * Envía un evento y espera confirmación (operación bloqueante)
     * Usar solo cuando es crítico garantizar que el evento fue enviado
     */
    public void sendAuditEventSync(DomainEvent event) {
        try {
            log.info("Enviando evento de auditoría SINCRÓNICO: {}", event.getEventType());

            String key = event.getAggregateId() != null
                    ? event.getAggregateId().toString()
                    : event.getEventId();

            CompletableFuture<SendResult<String, Object>> future =
                    kafkaTemplate.send(auditTopic, key, event);

            // Esperar hasta 5 segundos por la confirmación
            SendResult<String, Object> result = future.get(5, TimeUnit.SECONDS);

            log.info("Evento {} enviado sincrónicamente - Offset: {}",
                    event.getEventType(),
                    result.getRecordMetadata().offset());

        } catch (Exception e) {
            log.error("Error en envío sincrónico de evento de auditoría: {}", e.getMessage(), e);
            throw new RuntimeException("Fallo al enviar evento de auditoría", e);
        }
    }
}

