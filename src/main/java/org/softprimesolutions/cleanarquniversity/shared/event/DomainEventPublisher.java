package org.softprimesolutions.cleanarquniversity.shared.event;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * Publicador de eventos de dominio optimizado (patrón Observer + Mediator)
 *
 * Características V2.0:
 * - Thread-safe usando Spring ApplicationEventPublisher
 * - Integración transaccional con @TransactionalEventListener
 * - Métricas con Micrometer
 * - Logging estructurado
 * - Soporte para publicación síncrona y asíncrona
 *
 * Ventajas sobre implementación anterior:
 * - No usa lista en memoria (era thread-unsafe)
 * - Respeta boundaries transaccionales
 * - Mejor separación de concerns
 * - Compatible con arquitectura distribuida
 *
 * Uso:
 * <pre>
 * // Inyectar
 * private final DomainEventPublisher eventPublisher;
 *
 * // Publicar dentro de transacción
 * eventPublisher.publish(new EstudianteCreatedEvent(estudiante.getId()));
 *
 * // Publicar sin transacción (inmediato)
 * eventPublisher.publishImmediate(event);
 *
 * // Suscribirse en cualquier componente con:
 * {@literal @}TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
 * public void handleEvent(EstudianteCreatedEvent event) {
 *     // Procesar evento después del commit
 * }
 * </pre>
 *
 * @author Clean Architecture University
 * @version 2.0 - Thread-safe con Spring Events
 */
@Slf4j
@Component
public class DomainEventPublisher {

    private final ApplicationEventPublisher applicationEventPublisher;
    private final Counter eventsPublishedCounter;
    private final Counter eventsFailedCounter;

    public DomainEventPublisher(
            ApplicationEventPublisher applicationEventPublisher,
            MeterRegistry meterRegistry) {
        this.applicationEventPublisher = applicationEventPublisher;
        this.eventsPublishedCounter = Counter.builder("domain.events.published")
                .description("Total de eventos de dominio publicados")
                .register(meterRegistry);
        this.eventsFailedCounter = Counter.builder("domain.events.failed")
                .description("Total de eventos de dominio fallidos")
                .register(meterRegistry);
    }

    /**
     * Publica un evento de dominio dentro del contexto transaccional actual
     * Los listeners con @TransactionalEventListener se ejecutarán según su fase configurada
     *
     * @param event El evento de dominio a publicar
     * @param <T> Tipo del evento
     */
    @Transactional(propagation = Propagation.MANDATORY)
    public <T extends DomainEvent> void publish(T event) {
        if (event == null) {
            log.warn("⚠️ Intento de publicar evento null - ignorado");
            return;
        }

        try {
            log.debug("📢 Publicando evento de dominio: {} (ID: {})",
                    event.getEventType(),
                    event.getEventId());

            applicationEventPublisher.publishEvent(event);
            eventsPublishedCounter.increment();

            log.info("✅ Evento publicado exitosamente: {}", event.getEventType());

        } catch (Exception e) {
            eventsFailedCounter.increment();
            log.error("❌ Error publicando evento de dominio: {}",
                    event.getEventType(), e);

            // Re-lanzar para que la transacción haga rollback si es crítico
            throw new DomainEventPublicationException(
                    "Error publicando evento: " + event.getEventType(), e);
        }
    }

    /**
     * Publica un evento inmediatamente sin esperar transacción
     * Útil para eventos que no requieren consistencia transaccional
     *
     * @param event El evento de dominio a publicar
     * @param <T> Tipo del evento
     */
    public <T extends DomainEvent> void publishImmediate(T event) {
        if (event == null) {
            log.warn("⚠️ Intento de publicar evento null inmediato - ignorado");
            return;
        }

        try {
            log.debug("📢 Publicando evento inmediato: {} (ID: {})",
                    event.getEventType(),
                    event.getEventId());

            applicationEventPublisher.publishEvent(event);
            eventsPublishedCounter.increment();

            log.info("✅ Evento inmediato publicado: {}", event.getEventType());

        } catch (Exception e) {
            eventsFailedCounter.increment();
            log.error("❌ Error publicando evento inmediato: {}",
                    event.getEventType(), e);
            // No re-lanzar para no afectar flujo principal
        }
    }

    /**
     * Excepción para errores en publicación de eventos
     */
    public static class DomainEventPublicationException extends RuntimeException {
        public DomainEventPublicationException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}

