package org.softprimesolutions.cleanarquniversity.infrastructure.messaging;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.softprimesolutions.cleanarquniversity.domain.event.EstudianteMatriculadoEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;

/**
 * Consumidor optimizado de eventos de RabbitMQ para envío de notificaciones por email
 *
 * Características:
 * - Escucha la cola de emails y procesa notificaciones
 * - ACK automático para simplicidad
 * - Retry automático con backoff exponencial
 * - Dead Letter Queue automática para mensajes fallidos
 * - Logging estructurado para troubleshooting
 * - Validación robusta de datos
 *
 * @author Clean Architecture University
 * @version 2.1 - Simplificado basado en proyecto de referencia
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class EmailNotificationConsumer {

    private final JavaMailSender mailSender;

    @Value("${mail.from}")
    private String mailFrom;

    private static final int MAX_RETRY_ATTEMPTS = 3;
    private static final long INITIAL_BACKOFF_MS = 1000; // 1 segundo

    /**
     * Procesa eventos de matrícula y envía notificaciones por email
     * Usa ACK automático con retry logic integrado
     */
    @RabbitListener(
        queues = "${rabbitmq.queue}",
        containerFactory = "rabbitListenerContainerFactory"
    )
    public void handleEmailNotification(
            @Payload EstudianteMatriculadoEvent event,
            @Header(AmqpHeaders.CONSUMER_QUEUE) String queue,
            @Header(value = AmqpHeaders.DELIVERY_TAG, required = false) Long deliveryTag) {

        log.info("""
            ╔══════════════════════════════════════════════════════════════
            ║ RABBITMQ MESSAGE RECEIVED
            ╠══════════════════════════════════════════════════════════════
            ║ Queue:        {}
            ║ Delivery Tag: {}
            ║ Event ID:     {}
            ║ Event Type:   {}
            ║ Estudiante:   {} ({})
            ║ Curso:        {}
            ╚══════════════════════════════════════════════════════════════
            """, queue, deliveryTag, event.getEventId(), event.getEventType(),
            event.getEstudianteNombre(), event.getEstudianteEmail(),
            event.getCursoNombre());

        try {
            // Validar datos del evento
            validateEvent(event);

            // Enviar email con retry automático
            sendMatriculaConfirmationEmailWithRetry(event);

            log.info("✅ Email enviado exitosamente a: {} [Queue: {}]",
                    event.getEstudianteEmail(), queue);

        } catch (IllegalArgumentException e) {
            log.error("❌ Datos inválidos en el evento: {} [Queue: {}, DeliveryTag: {}]",
                    e.getMessage(), queue, deliveryTag);
            // El mensaje NO se reintenta y va al DLQ automáticamente
            throw new RuntimeException("Invalid event data", e);

        } catch (Exception e) {
            log.error("❌ Error procesando notificación de email: {} [Queue: {}, DeliveryTag: {}]",
                    e.getMessage(), queue, deliveryTag, e);
            // El mensaje irá al DLQ automáticamente
            throw new RuntimeException("Failed to process email notification", e);
        }
    }

    /**
     * Envía email con retry automático y backoff exponencial
     * Implementado según el patrón del proyecto de referencia
     */
    private void sendMatriculaConfirmationEmailWithRetry(EstudianteMatriculadoEvent event) {
        int attempt = 0;
        Exception lastException = null;

        while (attempt < MAX_RETRY_ATTEMPTS) {
            try {
                attempt++;
                sendMatriculaConfirmationEmail(event);

                log.info("📧 Email enviado exitosamente a: {} [Intento: {}/{}]",
                        event.getEstudianteEmail(), attempt, MAX_RETRY_ATTEMPTS);
                return; // Éxito, salir del método

            } catch (MailException e) {
                lastException = e;
                String errorMsg = e.getMessage();

                // Detectar rate limit de Mailtrap
                if (errorMsg != null && errorMsg.contains("Too many emails per second")) {
                    log.warn("⚠️ Rate limit de Mailtrap detectado. Intento {}/{}. Esperando antes de reintentar...",
                            attempt, MAX_RETRY_ATTEMPTS);

                    if (attempt < MAX_RETRY_ATTEMPTS) {
                        try {
                            // Backoff exponencial: 1s, 2s, 4s
                            long backoffTime = INITIAL_BACKOFF_MS * (long) Math.pow(2, attempt - 1);
                            Thread.sleep(backoffTime);
                        } catch (InterruptedException ie) {
                            Thread.currentThread().interrupt();
                            log.error("❌ Thread interrumpido durante backoff");
                            break;
                        }
                    }
                } else {
                    // Otro tipo de error, no reintentar
                    log.error("❌ Error enviando email (no rate limit): {}", errorMsg, e);
                    throw new RuntimeException("Failed to send email: " + errorMsg, e);
                }
            } catch (Exception e) {
                lastException = e;
                log.error("❌ Error inesperado enviando email: {}", e.getMessage(), e);
                throw new RuntimeException("Failed to send email", e);
            }
        }

        // Si llegamos aquí, agotamos los reintentos
        log.error("❌ Falló el envío de email después de {} intentos a: {}",
                MAX_RETRY_ATTEMPTS, event.getEstudianteEmail());
        throw new RuntimeException("Failed to send email after " + MAX_RETRY_ATTEMPTS + " attempts", lastException);
    }

    /**
     * Valida que el evento tenga todos los datos necesarios
     */
    private void validateEvent(EstudianteMatriculadoEvent event) {
        if (event == null) {
            throw new IllegalArgumentException("Evento nulo");
        }
        if (event.getEstudianteEmail() == null || event.getEstudianteEmail().isBlank()) {
            throw new IllegalArgumentException("Email del estudiante es requerido");
        }
        if (event.getEstudianteNombre() == null || event.getEstudianteNombre().isBlank()) {
            throw new IllegalArgumentException("Nombre del estudiante es requerido");
        }
        if (event.getCursoNombre() == null || event.getCursoNombre().isBlank()) {
            throw new IllegalArgumentException("Nombre del curso es requerido");
        }
    }

    /**
     * Envía el email de confirmación de matrícula
     */
    private void sendMatriculaConfirmationEmail(EstudianteMatriculadoEvent event) {
        log.info("📧 Preparando email para envío...");
        log.info("   From: {}", mailFrom);
        log.info("   To: {}", event.getEstudianteEmail());
        log.info("   Subject: Confirmación de Matrícula - {}", event.getCursoNombre());

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(mailFrom);
        message.setTo(event.getEstudianteEmail());
        message.setSubject("Confirmación de Matrícula - " + event.getCursoNombre());
        message.setText(buildEmailBody(event));

        log.info("📤 Enviando email a través de JavaMailSender...");
        try {
            mailSender.send(message);
            log.info("✅ Email enviado exitosamente por JavaMailSender");
        } catch (Exception e) {
            log.error("❌ Error al enviar email: {}", e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Construye el cuerpo del email con formato profesional
     */
    private String buildEmailBody(EstudianteMatriculadoEvent event) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String fechaMatricula = event.getOccurredOn() != null
                ? event.getOccurredOn().format(formatter)
                : "N/A";

        return String.format("""
                Estimado/a %s,
                
                ¡Felicitaciones! Su matrícula ha sido confirmada exitosamente.
                
                ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
                DETALLES DE LA MATRÍCULA
                ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
                
                📚 Curso: %s
                🏫 Sección: %s
                📅 Fecha de matrícula: %s
                🔖 ID de matrícula: %s
                
                ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
                
                Le deseamos mucho éxito en su proceso de aprendizaje.
                
                Si tiene alguna consulta, no dude en contactarnos.
                
                Atentamente,
                Sistema de Gestión Universitaria
                
                ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
                Este es un correo automático, por favor no responder.
                """,
                event.getEstudianteNombre(),
                event.getCursoNombre(),
                event.getSeccionCodigo() != null ? event.getSeccionCodigo() : "N/A",
                fechaMatricula,
                event.getMatriculaId() != null ? event.getMatriculaId() : "N/A"
        );
    }
}

