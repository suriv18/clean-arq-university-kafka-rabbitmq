package org.softprimesolutions.cleanarquniversity.infrastructure.messaging;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Map;

/**
 * Consumidor optimizado de eventos de auditoría desde Kafka
 *
 * Características:
 * - Procesa eventos de auditoría del topic de Kafka
 * - ACK manual para control preciso del offset
 * - Logging estructurado con formato visual mejorado
 * - Validación robusta de eventos
 * - Procesamiento diferenciado por tipo de evento
 * - Manejo de errores con retry automático
 *
 * En producción esto podría:
 * - Guardar en una base de datos de auditoría (MongoDB, Cassandra)
 * - Enviar a un sistema de análisis (Elasticsearch, Splunk)
 * - Generar métricas y alertas
 * - Alimentar dashboards de monitoreo en tiempo real
 * - Integrar con sistemas SIEM para seguridad
 *
 * @author Clean Architecture University
 * @version 2.0 - Optimizado para Java 21 y Spring Boot 3.5.7
 */
@Slf4j
@Component
public class AuditEventConsumer {

    /**
     * Consume eventos de auditoría con ACK manual para mayor control
     */
    @KafkaListener(
        topics = "${kafka.topic.audit}",
        groupId = "${kafka.consumer.group-id}",
        containerFactory = "kafkaListenerContainerFactory"
    )
    public void consumeAuditEvent(
            @Payload Map<String, Object> event,
            ConsumerRecord<String, Object> record,
            Acknowledgment acknowledgment,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset) {

        long startTime = System.currentTimeMillis();

        try {
            log.info("╔═══════════════════════════════════════════════════════════════╗");
            log.info("║          EVENTO DE AUDITORÍA RECIBIDO DE KAFKA               ║");
            log.info("╠═══════════════════════════════════════════════════════════════╣");
            log.info("║ Partition: {} | Offset: {} | Key: {}",
                    partition, offset, record.key());
            log.info("║ Timestamp: {}",
                    LocalDateTime.ofInstant(Instant.ofEpochMilli(record.timestamp()), ZoneId.systemDefault()));
            log.info("╠═══════════════════════════════════════════════════════════════╣");
            log.info("║ Event ID: {}", event.get("eventId"));
            log.info("║ Event Type: {}", event.get("eventType"));
            log.info("║ Occurred On: {}", event.get("occurredOn"));
            log.info("║ Aggregate ID: {}", event.get("aggregateId"));
            log.info("║ Version: {}", event.getOrDefault("version", "1.0"));
            log.info("╠═══════════════════════════════════════════════════════════════╣");

            // Validar evento
            validateAuditEvent(event);

            // Procesar evento según su tipo
            processAuditEvent(event);

            // Aquí podrías guardar en base de datos de auditoría
            // auditRepository.save(AuditEntry.from(event));

            // Confirmar procesamiento exitoso (ACK)
            acknowledgment.acknowledge();

            long processingTime = System.currentTimeMillis() - startTime;
            log.info("║ Procesamiento completado en {} ms", processingTime);
            log.info("║ Mensaje confirmado (ACK)");
            log.info("╚═══════════════════════════════════════════════════════════════╝");

        } catch (IllegalArgumentException e) {
            log.error("╠═══════════════════════════════════════════════════════════════╣");
            log.error("║ ERROR: Datos inválidos en el evento de auditoría");
            log.error("║ Detalle: {}", e.getMessage());
            log.error("║ Evento: {}", event);
            log.error("╚═══════════════════════════════════════════════════════════════╝");

            // ACK para evitar reprocessar mensajes con datos inválidos
            acknowledgment.acknowledge();

        } catch (Exception e) {
            log.error("╠═══════════════════════════════════════════════════════════════╣");
            log.error("║ ERROR INESPERADO al procesar evento de auditoría");
            log.error("║ Partition: {} | Offset: {}", partition, offset);
            log.error("║ Error: {}", e.getMessage(), e);
            log.error("╚═══════════════════════════════════════════════════════════════╝");

            // NO hacer ACK - Kafka reintentará según la configuración
            // El error handler configurado manejará los reintentos
            throw new RuntimeException("Error procesando evento de auditoría", e);
        }
    }

    /**
     * Valida que el evento tenga los campos mínimos requeridos
     */
    private void validateAuditEvent(Map<String, Object> event) {
        if (event == null || event.isEmpty()) {
            throw new IllegalArgumentException("Evento de auditoría vacío o nulo");
        }

        if (!event.containsKey("eventId") || event.get("eventId") == null) {
            throw new IllegalArgumentException("eventId es requerido");
        }

        if (!event.containsKey("eventType") || event.get("eventType") == null) {
            throw new IllegalArgumentException("eventType es requerido");
        }

        if (!event.containsKey("occurredOn") || event.get("occurredOn") == null) {
            throw new IllegalArgumentException("occurredOn es requerido");
        }
    }

    /**
     * Procesa el evento según su tipo
     * En producción, aquí irían las lógicas específicas de negocio
     */
    private void processAuditEvent(Map<String, Object> event) {
        String eventType = (String) event.get("eventType");

        log.info("║ Procesando evento de tipo: {}", eventType);

        switch (eventType) {
            case "ESTUDIANTE_MATRICULADO" -> processEstudianteMatriculado(event);
            case "MATRICULA_CANCELADA" -> processMatriculaCancelada(event);
            case "PAGO_MATRICULA_REALIZADO" -> processPagoRealizado(event);
            case "CURSO_CAMBIADO" -> processCursoCambiado(event);
            default -> processGenericEvent(event);
        }
    }

    private void processEstudianteMatriculado(Map<String, Object> event) {
        log.info("║ 📝 Estudiante Matriculado");
        log.info("║    - Estudiante: {}", event.get("estudianteNombre"));
        log.info("║    - Curso: {}", event.get("cursoNombre"));
        log.info("║    - Sección: {}", event.get("seccionCodigo"));
        log.info("║    - Email: {}", event.get("estudianteEmail"));

        // Aquí podrías:
        // - Actualizar estadísticas de matrículas
        // - Generar reportes en tiempo real
        // - Enviar a sistema de analytics
    }

    private void processMatriculaCancelada(Map<String, Object> event) {
        log.info("║ ❌ Matrícula Cancelada");
        log.info("║    - Matrícula ID: {}", event.get("matriculaId"));
        log.info("║    - Estudiante: {}", event.get("estudianteNombre"));
        log.info("║    - Curso: {}", event.get("cursoNombre"));
        log.info("║    - Motivo: {}", event.get("motivo"));

        // Aquí podrías:
        // - Actualizar métricas de cancelaciones
        // - Generar alertas si hay muchas cancelaciones
        // - Analizar patrones de cancelación
    }

    private void processPagoRealizado(Map<String, Object> event) {
        log.info("║ 💰 Pago Realizado");
        log.info("║    - Matrícula ID: {}", event.get("matriculaId"));
        log.info("║    - Monto: {}", event.get("monto"));
        log.info("║    - Método: {}", event.getOrDefault("metodoPago", "N/A"));

        // Aquí podrías:
        // - Actualizar reportes financieros
        // - Generar estadísticas de pagos
        // - Integrar con sistema contable
    }

    private void processCursoCambiado(Map<String, Object> event) {
        log.info("║ 🔄 Curso Cambiado");
        log.info("║    - Estudiante: {}", event.get("estudianteNombre"));
        log.info("║    - Curso Anterior: {}", event.get("cursoAnteriorNombre"));
        log.info("║    - Curso Nuevo: {}", event.get("cursoNuevoNombre"));
        log.info("║    - Motivo: {}", event.getOrDefault("motivo", "N/A"));

        // Aquí podrías:
        // - Analizar patrones de cambio de curso
        // - Generar alertas de cursos con problemas
        // - Actualizar disponibilidad de cupos
    }


    private void processGenericEvent(Map<String, Object> event) {
        log.info("║ 📋 Evento Genérico");
        log.info("║    - Tipo: {}", event.get("eventType"));
        log.info("║    - Datos: {}", event);

        // Procesar otros tipos de eventos
    }
}

