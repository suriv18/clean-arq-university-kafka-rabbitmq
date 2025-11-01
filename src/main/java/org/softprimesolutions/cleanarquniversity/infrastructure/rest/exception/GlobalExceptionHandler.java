package org.softprimesolutions.cleanarquniversity.infrastructure.rest.exception;

import org.softprimesolutions.cleanarquniversity.shared.exception.BusinessRuleException;
import org.softprimesolutions.cleanarquniversity.shared.exception.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Manejador global de excepciones para la capa de infraestructura REST
 * Convierte excepciones de dominio a respuestas HTTP apropiadas
 *
 * Pertenece a la capa de infraestructura porque maneja aspectos técnicos de HTTP
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja excepciones cuando una entidad no es encontrada
     * HTTP 404 - Not Found
     */
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleEntityNotFoundException(
            EntityNotFoundException ex, WebRequest request) {
        Map<String, Object> body = buildErrorResponse(
            ex.getMessage(),
            HttpStatus.NOT_FOUND.value(),
            "ENTITY_NOT_FOUND"
        );
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    /**
     * Maneja excepciones de violación de reglas de negocio
     * HTTP 422 - Unprocessable Entity
     */
    @ExceptionHandler(BusinessRuleException.class)
    public ResponseEntity<Map<String, Object>> handleBusinessRuleException(
            BusinessRuleException ex, WebRequest request) {
        Map<String, Object> body = buildErrorResponse(
            ex.getMessage(),
            HttpStatus.UNPROCESSABLE_ENTITY.value(),
            "BUSINESS_RULE_VIOLATION"
        );
        return new ResponseEntity<>(body, HttpStatus.UNPROCESSABLE_ENTITY);
    }

    /**
     * Maneja excepciones de argumentos inválidos (validación)
     * HTTP 400 - Bad Request
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgumentException(
            IllegalArgumentException ex, WebRequest request) {
        Map<String, Object> body = buildErrorResponse(
            ex.getMessage(),
            HttpStatus.BAD_REQUEST.value(),
            "INVALID_ARGUMENT"
        );
        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja cualquier otra excepción no controlada
     * HTTP 500 - Internal Server Error
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGlobalException(
            Exception ex, WebRequest request) {
        Map<String, Object> body = buildErrorResponse(
            "Error interno del servidor. Por favor contacte al administrador.",
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            "INTERNAL_SERVER_ERROR"
        );

        // Log the actual exception for debugging (in production, use proper logging)
        ex.printStackTrace();

        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Construye un objeto de respuesta de error estandarizado
     */
    private Map<String, Object> buildErrorResponse(String message, int status, String errorCode) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("message", message);
        body.put("status", status);
        body.put("error", errorCode);
        return body;
    }
}

