package org.softprimesolutions.cleanarquniversity.infrastructure.config;

import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.retry.RetryConfig;
import io.github.resilience4j.retry.RetryRegistry;
import io.github.resilience4j.bulkhead.BulkheadConfig;
import io.github.resilience4j.bulkhead.BulkheadRegistry;
import io.github.resilience4j.timelimiter.TimeLimiterConfig;
import io.github.resilience4j.timelimiter.TimeLimiterRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

/**
 * Configuración de Resilience4j para patrones de resiliencia
 *
 * Implementa:
 * - Circuit Breaker: Previene cascading failures
 * - Retry: Reintentos con exponential backoff
 * - Bulkhead: Limita concurrencia para prevenir resource exhaustion
 * - Time Limiter: Timeouts para operaciones lentas
 *
 * Casos de uso:
 * - Circuit Breaker: RabbitMQ, Kafka, servicios externos
 * - Retry: Operaciones de red transitorias
 * - Bulkhead: Proteger pools de conexiones DB/Redis
 * - Time Limiter: Operaciones asíncronas
 *
 * @author Clean Architecture University
 * @version 2.0 - Optimizado para Java 21
 */
@Slf4j
@Configuration
public class Resilience4jConfig {

    /**
     * Circuit Breaker para servicios de mensajería (RabbitMQ/Kafka)
     *
     * Configuración:
     * - Failure rate threshold: 50% (si 50% de llamadas fallan, abre el circuito)
     * - Wait duration in open state: 60 segundos
     * - Sliding window: 10 llamadas
     * - Permitted calls in half-open: 3 llamadas de prueba
     */
    @Bean
    public CircuitBreakerRegistry circuitBreakerRegistry() {
        log.info("🔧 Configurando Circuit Breakers");

        CircuitBreakerConfig defaultConfig = CircuitBreakerConfig.custom()
                .failureRateThreshold(50)
                .waitDurationInOpenState(Duration.ofSeconds(60))
                .slidingWindowType(CircuitBreakerConfig.SlidingWindowType.COUNT_BASED)
                .slidingWindowSize(10)
                .permittedNumberOfCallsInHalfOpenState(3)
                .minimumNumberOfCalls(5)
                .automaticTransitionFromOpenToHalfOpenEnabled(true)
                .recordExceptions(Exception.class)
                .build();

        // Config específico para servicios de mensajería
        CircuitBreakerConfig messagingConfig = CircuitBreakerConfig.custom()
                .failureRateThreshold(60) // Más tolerante
                .waitDurationInOpenState(Duration.ofSeconds(30)) // Recuperación más rápida
                .slidingWindowSize(15)
                .permittedNumberOfCallsInHalfOpenState(5)
                .minimumNumberOfCalls(8)
                .automaticTransitionFromOpenToHalfOpenEnabled(true)
                .build();

        CircuitBreakerRegistry registry = CircuitBreakerRegistry.of(defaultConfig);

        // Registrar circuit breakers específicos
        registry.circuitBreaker("rabbitmq", messagingConfig);
        registry.circuitBreaker("kafka", messagingConfig);

        log.info("✅ Circuit Breakers configurados: default, rabbitmq, kafka");

        return registry;
    }

    /**
     * Retry con exponential backoff
     *
     * Configuración:
     * - Max attempts: 3
     * - Wait duration: 1 segundo inicial
     * - Exponential multiplier: 2x
     */
    @Bean
    public RetryRegistry retryRegistry() {
        log.info("🔧 Configurando Retry policies");

        RetryConfig defaultConfig = RetryConfig.custom()
                .maxAttempts(3)
                .waitDuration(Duration.ofSeconds(1))
                .retryExceptions(Exception.class)
                .build();

        // Config para operaciones de mensajería (más reintentos)
        RetryConfig messagingRetryConfig = RetryConfig.custom()
                .maxAttempts(5)
                .intervalFunction(io.github.resilience4j.core.IntervalFunction.ofExponentialBackoff(500, 2.0))
                .retryExceptions(Exception.class)
                .build();

        RetryRegistry registry = RetryRegistry.of(defaultConfig);

        registry.retry("messaging", messagingRetryConfig);

        log.info("✅ Retry policies configurados: default, messaging");

        return registry;
    }

    /**
     * Bulkhead para limitar concurrencia
     *
     * Protege recursos compartidos como:
     * - Pools de conexiones de DB
     * - Conexiones Redis
     * - Operaciones de I/O intensivas
     */
    @Bean
    public BulkheadRegistry bulkheadRegistry() {
        log.info("🔧 Configurando Bulkheads");

        BulkheadConfig defaultConfig = BulkheadConfig.custom()
                .maxConcurrentCalls(10)
                .maxWaitDuration(Duration.ofMillis(500))
                .build();

        // Config para operaciones de base de datos
        BulkheadConfig databaseConfig = BulkheadConfig.custom()
                .maxConcurrentCalls(20) // Más concurrencia para DB
                .maxWaitDuration(Duration.ofSeconds(1))
                .build();

        // Config para operaciones de mensajería
        BulkheadConfig messagingConfig = BulkheadConfig.custom()
                .maxConcurrentCalls(15)
                .maxWaitDuration(Duration.ofMillis(300))
                .build();

        BulkheadRegistry registry = BulkheadRegistry.of(defaultConfig);

        registry.bulkhead("database", databaseConfig);
        registry.bulkhead("messaging", messagingConfig);

        log.info("✅ Bulkheads configurados: default, database, messaging");

        return registry;
    }

    /**
     * Time Limiter para operaciones asíncronas
     */
    @Bean
    public TimeLimiterRegistry timeLimiterRegistry() {
        log.info("🔧 Configurando Time Limiters");

        TimeLimiterConfig defaultConfig = TimeLimiterConfig.custom()
                .timeoutDuration(Duration.ofSeconds(5))
                .cancelRunningFuture(true)
                .build();

        // Config para operaciones de mensajería (timeout más largo)
        TimeLimiterConfig messagingConfig = TimeLimiterConfig.custom()
                .timeoutDuration(Duration.ofSeconds(10))
                .cancelRunningFuture(true)
                .build();

        TimeLimiterRegistry registry = TimeLimiterRegistry.of(defaultConfig);

        registry.timeLimiter("messaging", messagingConfig);

        log.info("✅ Time Limiters configurados: default, messaging");

        return registry;
    }
}

