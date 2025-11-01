package org.softprimesolutions.cleanarquniversity.infrastructure.event.handler;

import org.softprimesolutions.cleanarquniversity.domain.entity.event.MatriculaRealizadaEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * Event Handler para MatriculaRealizadaEvent
 *
 * Este handler se ejecuta cuando se realiza una matrícula.
 * Puede realizar acciones como:
 * - Enviar notificación al estudiante
 * - Actualizar estadísticas
 * - Generar factura
 * - Notificar al profesor
 */
@Component
public class MatriculaRealizadaEventHandler {

    private static final Logger log = LoggerFactory.getLogger(MatriculaRealizadaEventHandler.class);

    @Async
    @EventListener
    public void handleMatriculaRealizada(MatriculaRealizadaEvent event) {
        log.info("📚 Procesando evento: {}", event);

        try {
            // Enviar notificación al estudiante
            notificarEstudiante(event);

            // Generar documento de matrícula
            generarDocumentoMatricula(event);

            // Actualizar estadísticas
            actualizarEstadisticas(event);

            log.info("✅ Evento procesado exitosamente para matrícula ID: {}", event.getMatriculaId());

        } catch (Exception e) {
            log.error("❌ Error procesando MatriculaRealizadaEvent: {}", e.getMessage(), e);
        }
    }

    private void notificarEstudiante(MatriculaRealizadaEvent event) {
        log.info("📧 Notificando a estudiante ID: {} sobre matrícula ID: {}",
            event.getEstudianteId(), event.getMatriculaId());

        // En producción, enviar email/SMS
        // notificationService.send(event.getEstudianteId(), "Matrícula confirmada", details);
    }

    private void generarDocumentoMatricula(MatriculaRealizadaEvent event) {
        log.info("📄 Generando documento de matrícula ID: {}", event.getMatriculaId());
        log.info("   Costo: {} PEN", event.getCosto());

        // En producción, generar PDF
        // pdfService.generateMatriculaDocument(event.getMatriculaId());
    }

    private void actualizarEstadisticas(MatriculaRealizadaEvent event) {
        log.info("📊 Actualizando estadísticas de matrícula para sección ID: {}", event.getSeccionId());

        // En producción, actualizar dashboard/métricas
        // metricsService.incrementMatriculas(event.getSeccionId());
    }
}

