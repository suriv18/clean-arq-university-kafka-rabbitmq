package org.softprimesolutions.cleanarquniversity.infrastructure.messaging;

import io.github.resilience4j.retry.Retry;
import lombok.extern.slf4j.Slf4j;
import org.softprimesolutions.cleanarquniversity.application.port.out.EventPublisherPort;
import org.softprimesolutions.cleanarquniversity.domain.event.DomainEvent;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Adaptador optimizado para publicar eventos en RabbitMQ
 *
 * Características:
 * - Implementa EventPublisherPort siguiendo Clean Architecture
 * - Publisher confirmations para garantía de entrega
 * - Routing flexible mediante exchange y routing keys
 * - Retry automático con exponential backoff
 * - Logging estructurado para troubleshooting
 * - Manejo diferenciado de errores críticos vs no críticos
 * - Soporte para callbacks asíncronos
 *
 * @author Clean Architecture University
 * @version 2.0 - Optimizado para Java 21 y Spring Boot 3.5.7
 */
@Slf4j
@Component
public class RabbitMQEventPublisher implements EventPublisherPort {

    private final RabbitTemplate rabbitTemplate;
    private final io.github.resilience4j.circuitbreaker.CircuitBreaker circuitBreaker;
    private final io.github.resilience4j.retry.Retry retry;
    private volatile boolean rabbitMQAvailable = true;

    @Value("${rabbitmq.exchange}")
    private String exchange;

    @Value("${rabbitmq.routing-key}")
    private String routingKey;

    public RabbitMQEventPublisher(
            RabbitTemplate rabbitTemplate,
            io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry circuitBreakerRegistry,
            io.github.resilience4j.retry.RetryRegistry retryRegistry) {
        this.rabbitTemplate = rabbitTemplate;
        this.circuitBreaker = circuitBreakerRegistry.circuitBreaker("rabbitmq");
        this.retry = retryRegistry.retry("messaging");

        // Log eventos del circuit breaker
        this.circuitBreaker.getEventPublisher()
                .onStateTransition(event -> log.warn("⚡ RabbitMQ Circuit Breaker cambió de estado: {}", event))
                .onError(event -> log.error("❌ RabbitMQ Circuit Breaker detectó error: {}", event.getThrowable().getMessage()));
    }

    /**
     * Constructor que configura los callbacks para confirmaciones
     * Basado en el proyecto de referencia
     */
    @jakarta.annotation.PostConstruct
    public void init() {
        // Configurar callbacks para confirmaciones
        rabbitTemplate.setConfirmCallback((correlationData, ack, cause) -> {
            if (ack) {
                log.debug("✅ Mensaje confirmado por RabbitMQ broker");
            } else {
                log.error("❌ Mensaje rechazado por RabbitMQ broker: {}", cause);
            }
        });

        rabbitTemplate.setReturnsCallback(returned -> {
            log.warn("""
                ⚠️ Mensaje retornado (no enrutado):
                   Reply Code: {}
                   Reply Text: {}
                   Exchange:   {}
                   Routing Key: {}
                """, returned.getReplyCode(), returned.getReplyText(),
                returned.getExchange(), returned.getRoutingKey());
        });

        // Verificar conexión inicial
        try {
            rabbitTemplate.execute(channel -> {
                log.info("✅ RabbitMQ connection verificada exitosamente");
                return null;
            });
            rabbitMQAvailable = true;
        } catch (Exception e) {
            log.warn("⚠️ RabbitMQ no disponible inicialmente: {}. Se reintentará con cada mensaje.",
                    e.getMessage());
        }
    }

    @Override
    public void publishEvent(DomainEvent event) {
        if (event == null) {
            log.warn("Intento de publicar evento nulo a RabbitMQ - ignorado");
            return;
        }

        try {
            // Decorar la operación con Circuit Breaker y Retry
            Runnable operation = circuitBreaker.decorateRunnable(() -> {
                try {
                    sendToRabbitMQ(event);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });

            Runnable operationWithRetry = Retry.decorateRunnable(retry, operation);
            operationWithRetry.run();

            rabbitMQAvailable = true;

        } catch (Exception e) {
            log.error("❌ Error enviando evento a RabbitMQ (después de Circuit Breaker y Retry): {}",
                    e.getMessage(), e);
            rabbitMQAvailable = false;

            // Fallback: registrar en logs
            log.info("""
                📧 Fallback - Event info:
                   Type:  {}
                   ID:    {}
                """, event.getEventType(), event.getEventId());

            // No lanzar excepción para no fallar la operación principal
        }
    }

    /**
     * Método interno para enviar mensaje a RabbitMQ
     */
    private void sendToRabbitMQ(DomainEvent event) {
        log.info("📤 Enviando evento a RabbitMQ: {} -> {}", exchange, event.getEventType());

        rabbitTemplate.convertAndSend(exchange, routingKey, event, message -> {
            // Agregar headers personalizados
            message.getMessageProperties().setContentType("application/json");
            message.getMessageProperties().setHeader("event-type", event.getEventType());
            message.getMessageProperties().setHeader("event-id", event.getEventId());
            message.getMessageProperties().setHeader("timestamp", System.currentTimeMillis());
            return message;
        });

        log.info("""
            ✅ Evento enviado exitosamente a RabbitMQ
               Exchange:    {}
               Routing Key: {}
               Event Type:  {}
               Event ID:    {}
            """, exchange, routingKey, event.getEventType(), event.getEventId());
    }

    @Override
    public void publishEmailNotification(DomainEvent event) {
        if (event == null) {
            log.warn("Intento de publicar notificación de email con evento nulo - ignorado");
            return;
        }

        try {
            log.info("📤 Enviando notificación de email a RabbitMQ: {}", event.getEventType());

            rabbitTemplate.convertAndSend(exchange, routingKey, event, message -> {
                // Agregar headers personalizados
                message.getMessageProperties().setContentType("application/json");
                message.getMessageProperties().setHeader("event-type", event.getEventType());
                message.getMessageProperties().setHeader("event-id", event.getEventId());
                message.getMessageProperties().setHeader("notification-type", "email");
                message.getMessageProperties().setHeader("timestamp", System.currentTimeMillis());
                return message;
            });

            log.info("""
                ✅ Notificación de email enviada exitosamente
                   Exchange:    {}
                   Routing Key: {}
                   Event Type:  {}
                """, exchange, routingKey, event.getEventType());

            rabbitMQAvailable = true;

        } catch (Exception e) {
            log.error("❌ Error enviando notificación de email: {}", e.getMessage(), e);
            rabbitMQAvailable = false;

            // Fallback: registrar en logs
            log.info("""
                📧 Fallback - Email notification info:
                   Event Type: {}
                   Event ID:   {}
                """, event.getEventType(), event.getEventId());

            // NO lanzamos excepción para notificaciones de email
            // El email es importante pero no debe romper transacciones críticas
        }
    }

    /**
     * Verifica si RabbitMQ está disponible
     */
    public boolean isRabbitMQAvailable() {
        return rabbitMQAvailable;
    }

    /**
     * Publica un evento con routing key personalizado
     */
    public void publishEventWithRoutingKey(DomainEvent event, String customRoutingKey) {
        try {
            log.info("Publicando evento {} con routing key personalizado: {}",
                    event.getEventType(), customRoutingKey);

            CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());
            rabbitTemplate.convertAndSend(exchange, customRoutingKey, event, correlationData);

            log.info("Evento {} publicado con routing key: {}",
                    event.getEventType(), customRoutingKey);

        } catch (Exception e) {
            log.error("Error al publicar evento con routing key personalizado: {}", e.getMessage(), e);
            throw new RuntimeException("Error al publicar evento a RabbitMQ", e);
        }
    }
}

