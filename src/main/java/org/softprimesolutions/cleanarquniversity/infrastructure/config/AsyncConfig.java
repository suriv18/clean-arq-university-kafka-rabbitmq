package org.softprimesolutions.cleanarquniversity.infrastructure.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/**
 * Configuración de procesamiento asíncrono con Virtual Threads de Java 21
 *
 * Virtual Threads (Project Loom):
 * - Threads ligeros gestionados por la JVM
 * - Millones de threads concurrentes con mínimo overhead
 * - Ideal para operaciones I/O-bound (DB, HTTP, mensajería)
 * - Simplifica código asíncrono sin callbacks complejos
 *
 * Beneficios:
 * - Mayor throughput con menos recursos
 * - Código más simple y mantenible
 * - Stack traces completos para debugging
 * - Compatible con código existente
 *
 * @author Clean Architecture University
 * @version 2.0 - Optimizado para Java 21
 */
@Slf4j
@Configuration
@EnableAsync
public class AsyncConfig {

    /**
     * Executor principal usando Virtual Threads de Java 21
     * Usa para @Async sin nombre específico
     */
    @Bean(name = "taskExecutor")
    public Executor taskExecutor() {
        log.info("🚀 Configurando TaskExecutor con Virtual Threads de Java 21");
        return Executors.newVirtualThreadPerTaskExecutor();
    }

    /**
     * Executor para operaciones de mensajería (RabbitMQ/Kafka)
     * Alto throughput con Virtual Threads
     */
    @Bean(name = "messagingExecutor")
    public Executor messagingExecutor() {
        log.info("🚀 Configurando MessagingExecutor con Virtual Threads");
        return Executors.newVirtualThreadPerTaskExecutor();
    }

    /**
     * Executor tradicional con Platform Threads para operaciones CPU-bound
     * Usar cuando la operación es computacionalmente intensiva (no I/O)
     */
    @Bean(name = "cpuBoundExecutor")
    public Executor cpuBoundExecutor() {
        log.info("🔧 Configurando CPUBoundExecutor con Platform Threads");

        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(Runtime.getRuntime().availableProcessors());
        executor.setMaxPoolSize(Runtime.getRuntime().availableProcessors() * 2);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("cpu-bound-");
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(60);
        executor.initialize();

        return executor;
    }

    /**
     * Executor para scheduled tasks con Virtual Threads
     */
    @Bean(name = "scheduledExecutor")
    public Executor scheduledExecutor() {
        log.info("🚀 Configurando ScheduledExecutor con Virtual Threads");
        return Executors.newVirtualThreadPerTaskExecutor();
    }
}

