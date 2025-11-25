package org.softprimesolutions.cleanarquniversity.application.port.out;

import org.softprimesolutions.cleanarquniversity.domain.event.DomainEvent;

/**
 * Puerto de salida para publicar eventos en RabbitMQ
 * Implementa el patrón Publisher en arquitectura orientada a eventos
 */
public interface EventPublisherPort {

    /**
     * Publica un evento de dominio en RabbitMQ para notificaciones en tiempo real
     *
     * @param event El evento de dominio a publicar
     */
    void publishEvent(DomainEvent event);

    /**
     * Publica un evento para envío de notificación por email
     *
     * @param event El evento que contiene información para el email
     */
    void publishEmailNotification(DomainEvent event);
}

