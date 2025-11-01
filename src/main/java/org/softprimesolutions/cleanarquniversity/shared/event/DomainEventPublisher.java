package org.softprimesolutions.cleanarquniversity.shared.event;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Publicador de eventos de dominio (patrón Observer)
 *
 * Permite que diferentes partes del sistema se suscriban a eventos
 * sin acoplamiento directo.
 *
 * Uso:
 * <pre>
 * // Inyectar
 * private final DomainEventPublisher eventPublisher;
 *
 * // Suscribirse
 * eventPublisher.subscribe(EstudianteCreatedEvent.class, event -> {
 *     // Manejar evento
 * });
 *
 * // Publicar
 * eventPublisher.publish(new EstudianteCreatedEvent(estudiante.getId()));
 * </pre>
 */
@Component
public class DomainEventPublisher {

    private final List<Subscription<?>> subscriptions = new ArrayList<>();


    /**
     * Suscribe un handler a un tipo específico de evento
     */
    public <T extends DomainEvent> void subscribe(Class<T> eventType, Consumer<T> handler) {
        subscriptions.add(new Subscription<>(eventType, handler));
    }

    /**
     * Publica un evento a todos los suscriptores interesados
     */
    @SuppressWarnings("unchecked")
    public <T extends DomainEvent> void publish(T event) {
        subscriptions.stream()
            .filter(sub -> sub.eventType.isAssignableFrom(event.getClass()))
            .forEach(sub -> ((Subscription<T>) sub).handler.accept(event));
    }

    /**
     * Limpia todas las suscripciones (útil para testing)
     */
    public void reset() {
        subscriptions.clear();
    }

    private static class Subscription<T extends DomainEvent> {
        private final Class<T> eventType;
        private final Consumer<T> handler;

        public Subscription(Class<T> eventType, Consumer<T> handler) {
            this.eventType = eventType;
            this.handler = handler;
        }
    }
}

