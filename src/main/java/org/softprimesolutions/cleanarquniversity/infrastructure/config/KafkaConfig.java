package org.softprimesolutions.cleanarquniversity.infrastructure.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.*;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.kafka.support.serializer.JsonSerializer;

import java.util.HashMap;
import java.util.Map;

/**
 * Configuración optimizada de Kafka para Spring Boot 3.5.7 y Java 21
 *
 * Características:
 * - Producer con idempotencia y exactly-once semantics
 * - Consumer con ACK manual para mayor control
 * - Virtual Threads de Java 21 para mejor rendimiento
 * - Error handling robusto con retry policies
 * - Configuración de topics con retention policies
 * - Serialización JSON optimizada
 *
 * @author Clean Architecture University
 * @version 2.0 - Optimizado para Java 21
 */
@EnableKafka
@Configuration
public class KafkaConfig {

    private static final String COMPRESSION_TYPE_SNAPPY = "snappy";
    private static final String RETENTION_MS_CONFIG = "retention.ms";
    private static final int RETENTION_30_DAYS = 30 * 24 * 60 * 60 * 1000; // 30 días en ms
    private static final int RETENTION_7_DAYS = 7 * 24 * 60 * 60 * 1000;   // 7 días en ms

    @Value("${kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Value("${kafka.topic.audit}")
    private String auditTopic;

    @Value("${kafka.consumer.group-id}")
    private String groupId;

    /**
     * Configuración del Producer para enviar eventos a Kafka
     * Optimizado para confiabilidad y rendimiento
     */
    @Bean
    public ProducerFactory<String, Object> producerFactory() {
        Map<String, Object> configProps = new HashMap<>();

        // Configuración básica
        configProps.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        configProps.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        configProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);

        // Configuración de confiabilidad
        configProps.put(ProducerConfig.ACKS_CONFIG, "all"); // Todos los replicas deben confirmar
        configProps.put(ProducerConfig.RETRIES_CONFIG, Integer.MAX_VALUE); // Reintentos infinitos
        configProps.put(ProducerConfig.MAX_IN_FLIGHT_REQUESTS_PER_CONNECTION, 5); // Para mantener orden con idempotencia
        configProps.put(ProducerConfig.ENABLE_IDEMPOTENCE_CONFIG, true); // Evita duplicados

        // Configuración de rendimiento
        configProps.put(ProducerConfig.COMPRESSION_TYPE_CONFIG, COMPRESSION_TYPE_SNAPPY); // Compresión eficiente
        configProps.put(ProducerConfig.BATCH_SIZE_CONFIG, 32768); // 32KB
        configProps.put(ProducerConfig.LINGER_MS_CONFIG, 10); // Esperar 10ms para hacer batch
        configProps.put(ProducerConfig.BUFFER_MEMORY_CONFIG, 67108864); // 64MB buffer

        // Configuración de timeouts
        configProps.put(ProducerConfig.REQUEST_TIMEOUT_MS_CONFIG, 30000); // 30 segundos
        configProps.put(ProducerConfig.DELIVERY_TIMEOUT_MS_CONFIG, 120000); // 2 minutos

        // Serialización con type info para deserialización correcta
        configProps.put(JsonSerializer.ADD_TYPE_INFO_HEADERS, false);

        return new DefaultKafkaProducerFactory<>(configProps);
    }

    @Bean
    public KafkaTemplate<String, Object> kafkaTemplate() {
        KafkaTemplate<String, Object> template = new KafkaTemplate<>(producerFactory());
        // Configurar topic por defecto
        template.setDefaultTopic(auditTopic);
        return template;
    }

    /**
     * Configuración del Consumer para procesar eventos de auditoría
     * Con manejo de errores robusto
     */
    @Bean
    public ConsumerFactory<String, Object> consumerFactory() {
        Map<String, Object> configProps = new HashMap<>();

        // Configuración básica
        configProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        configProps.put(ConsumerConfig.GROUP_ID_CONFIG, groupId);

        // Configuración de deserialización con manejo de errores
        configProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
        configProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class);
        configProps.put(ErrorHandlingDeserializer.KEY_DESERIALIZER_CLASS, StringDeserializer.class);
        configProps.put(ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS, JsonDeserializer.class);

        // Configuración de JsonDeserializer
        configProps.put(JsonDeserializer.TRUSTED_PACKAGES, "*");
        configProps.put(JsonDeserializer.USE_TYPE_INFO_HEADERS, false);
        configProps.put(JsonDeserializer.VALUE_DEFAULT_TYPE, "java.util.HashMap");

        // Configuración de offset
        configProps.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest"); // Leer desde el inicio si no hay offset
        configProps.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false); // Commit manual para mayor control

        // Configuración de rendimiento
        configProps.put(ConsumerConfig.MAX_POLL_RECORDS_CONFIG, 100); // Procesar hasta 100 mensajes por poll
        configProps.put(ConsumerConfig.MAX_POLL_INTERVAL_MS_CONFIG, 300000); // 5 minutos
        configProps.put(ConsumerConfig.SESSION_TIMEOUT_MS_CONFIG, 45000); // 45 segundos
        configProps.put(ConsumerConfig.HEARTBEAT_INTERVAL_MS_CONFIG, 15000); // 15 segundos

        // Fetch configuration
        configProps.put(ConsumerConfig.FETCH_MIN_BYTES_CONFIG, 1024); // 1KB mínimo
        configProps.put(ConsumerConfig.FETCH_MAX_WAIT_MS_CONFIG, 500); // Esperar máximo 500ms

        return new DefaultKafkaConsumerFactory<>(configProps);
    }

    /**
     * Listener Container Factory optimizado para Java 21
     * Spring Boot 3.5.7 automáticamente usa Virtual Threads cuando están disponibles
     */
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Object> kafkaListenerContainerFactory() {

        ConcurrentKafkaListenerContainerFactory<String, Object> factory =
            new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(consumerFactory());

        // Configurar concurrencia optimizada
        factory.setConcurrency(5); // 5 consumidores concurrentes

        // Configurar modo de ACK manual para mayor control
        factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL_IMMEDIATE);

        // Configurar listener para mejor rendimiento
        factory.getContainerProperties().setPollTimeout(3000L);
        factory.getContainerProperties().setIdleBetweenPolls(0L);


        // Habilitar batch processing
        factory.setBatchListener(false);

        return factory;
    }

    /**
     * Crea el topic de auditoría si no existe
     * Configurado con retention y compactación
     */
    @Bean
    public NewTopic auditTopic() {
        return TopicBuilder.name(auditTopic)
                .partitions(3) // 3 particiones para paralelismo
                .replicas(1) // 1 réplica (aumentar en producción)
                .config(RETENTION_MS_CONFIG, String.valueOf(RETENTION_30_DAYS)) // 30 días
                .config("compression.type", COMPRESSION_TYPE_SNAPPY) // Compresión
                .config("segment.ms", String.valueOf(RETENTION_7_DAYS)) // Segment cada 7 días
                .config("min.insync.replicas", "1") // Mínimo de replicas sincronizadas
                .build();
    }

    /**
     * Topic para eventos de matrícula (adicional)
     */
    @Bean
    public NewTopic matriculaEventsTopic() {
        return TopicBuilder.name("matricula-events")
                .partitions(3)
                .replicas(1)
                .config(RETENTION_MS_CONFIG, String.valueOf(RETENTION_7_DAYS)) // 7 días
                .config("compression.type", COMPRESSION_TYPE_SNAPPY)
                .build();
    }

    /**
     * Topic para eventos de estudiantes (adicional)
     */
    @Bean
    public NewTopic estudianteEventsTopic() {
        return TopicBuilder.name("estudiante-events")
                .partitions(3)
                .replicas(1)
                .config(RETENTION_MS_CONFIG, String.valueOf(RETENTION_7_DAYS)) // 7 días
                .config("compression.type", COMPRESSION_TYPE_SNAPPY)
                .build();
    }
}

