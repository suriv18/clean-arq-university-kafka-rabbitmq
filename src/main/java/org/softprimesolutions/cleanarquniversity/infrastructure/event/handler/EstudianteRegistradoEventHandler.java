package org.softprimesolutions.cleanarquniversity.infrastructure.event.handler;

import org.softprimesolutions.cleanarquniversity.domain.entity.event.EstudianteRegistradoEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * Event Handler para EstudianteRegistradoEvent
 *
 * Este handler se ejecuta de forma asíncrona cuando un estudiante es registrado.
 * Puede realizar acciones como:
 * - Enviar email de bienvenida
 * - Crear usuario en el sistema de autenticación
 * - Generar código de estudiante
 * - Notificar a otros sistemas
 */
@Component
public class EstudianteRegistradoEventHandler {

    private static final Logger log = LoggerFactory.getLogger(EstudianteRegistradoEventHandler.class);

    @Async
    @EventListener
    public void handleEstudianteRegistrado(EstudianteRegistradoEvent event) {
        log.info("📧 Procesando evento: {}", event);

        try {
            // Simular envío de email de bienvenida
            enviarEmailBienvenida(event);

            // Simular generación de código de estudiante
            generarCodigoEstudiante(event);

            // Simular creación de usuario
            crearUsuarioSistema(event);

            log.info("✅ Evento procesado exitosamente para estudiante ID: {}", event.getEstudianteId());

        } catch (Exception e) {
            log.error("❌ Error procesando EstudianteRegistradoEvent: {}", e.getMessage(), e);
            // En un escenario real, aquí podríamos:
            // - Reintentar el proceso
            // - Enviar a una cola de errores
            // - Notificar al equipo de soporte
        }
    }

    private void enviarEmailBienvenida(EstudianteRegistradoEvent event) {
        // Simular envío de email
        log.info("📧 Enviando email de bienvenida a: {}", event.getEmail());
        log.info("   Asunto: Bienvenido {} {}", event.getNombre(), event.getApellido());

        // En producción, integrar con servicio de email (SendGrid, AWS SES, etc.)
        // emailService.send(event.getEmail(), "Bienvenida", template);
    }

    private void generarCodigoEstudiante(EstudianteRegistradoEvent event) {
        // Simular generación de código único
        String codigo = String.format("EST%06d", event.getEstudianteId());
        log.info("🆔 Código de estudiante generado: {}", codigo);

        // En producción, actualizar el registro del estudiante
        // estudianteRepository.actualizarCodigo(event.getEstudianteId(), codigo);
    }

    private void crearUsuarioSistema(EstudianteRegistradoEvent event) {
        // Simular creación de usuario en sistema de autenticación
        String username = event.getDocumentoIdentidad();
        log.info("👤 Usuario creado en sistema de autenticación: {}", username);

        // En producción, integrar con servicio de autenticación
        // authService.createUser(username, event.getEmail(), "ROLE_ESTUDIANTE");
    }
}

