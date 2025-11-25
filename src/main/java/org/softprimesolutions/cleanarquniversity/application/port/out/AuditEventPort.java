package org.softprimesolutions.cleanarquniversity.application.port.out;

import org.softprimesolutions.cleanarquniversity.domain.event.DomainEvent;

/**
 * Puerto de salida para enviar eventos de auditoría a Kafka
 * Kafka se usa para mantener un log inmutable de eventos para auditoría
 */
public interface AuditEventPort {

    /**
     * Envía un evento de dominio a Kafka para auditoría
     * Los eventos en Kafka son inmutables y permiten análisis histórico
     *
     * @param event El evento de dominio a auditar
     */
    void sendAuditEvent(DomainEvent event);

    /**
     * Envía un evento de auditoría con un topic específico
     *
     * @param topic El topic de Kafka
     * @param event El evento de dominio
     */
    void sendAuditEvent(String topic, DomainEvent event);
}

