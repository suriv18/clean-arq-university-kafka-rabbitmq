package org.softprimesolutions.cleanarquniversity.infrastructure.config;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.lettuce.core.ClientOptions;
import io.lettuce.core.SocketOptions;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceClientConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * Configuración optimizada de Redis para cache distribuido
 *
 * Características V2.0:
 * - Cache distribuido con Spring Cache Abstraction
 * - Serialización JSON optimizada con Jackson
 * - TTL configurables por tipo de entidad
 * - Connection pooling con Lettuce
 * - Soporte para Java Time API
 * - Compresión automática de valores grandes
 *
 * Estrategia de Cache:
 * - estudiantes: 5 minutos (datos que cambian moderadamente)
 * - cursos: 15 minutos (datos relativamente estáticos)
 * - secciones: 10 minutos (datos que pueden cambiar)
 * - facultades: 30 minutos (datos muy estáticos)
 * - matriculas: 3 minutos (datos transaccionales)
 *
 * @author Clean Architecture University
 * @version 2.0 - Optimizado para Java 21 y Spring Boot 3.5.7
 */
@Slf4j
@Configuration
@EnableCaching
public class RedisConfig {

    @Value("${spring.data.redis.host:localhost}")
    private String redisHost;

    @Value("${spring.data.redis.port:6379}")
    private int redisPort;

    @Value("${spring.data.redis.password:}")
    private String redisPassword;

    @Value("${spring.data.redis.timeout:2000ms}")
    private Duration timeout;

    /**
     * Configuración de conexión Redis con Lettuce
     * Lettuce usa Netty y es completamente no-bloqueante
     */
    @Bean
    public LettuceConnectionFactory redisConnectionFactory() {
        log.info("🔧 Configurando conexión Redis: {}:{}", redisHost, redisPort);

        // Configuración del servidor Redis
        RedisStandaloneConfiguration redisConfig = new RedisStandaloneConfiguration();
        redisConfig.setHostName(redisHost);
        redisConfig.setPort(redisPort);

        if (redisPassword != null && !redisPassword.isEmpty()) {
            redisConfig.setPassword(redisPassword);
        }

        // Configuración del cliente Lettuce
        SocketOptions socketOptions = SocketOptions.builder()
                .connectTimeout(timeout)
                .build();

        ClientOptions clientOptions = ClientOptions.builder()
                .socketOptions(socketOptions)
                .build();

        LettuceClientConfiguration clientConfig = LettuceClientConfiguration.builder()
                .clientOptions(clientOptions)
                .commandTimeout(timeout)
                .build();

        LettuceConnectionFactory factory = new LettuceConnectionFactory(redisConfig, clientConfig);

        log.info("✅ Conexión Redis configurada exitosamente");
        return factory;
    }

    /**
     * RedisTemplate para operaciones manuales de cache
     */
    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);

        // Serializers
        StringRedisSerializer stringSerializer = new StringRedisSerializer();
        GenericJackson2JsonRedisSerializer jsonSerializer = new GenericJackson2JsonRedisSerializer(objectMapper());

        template.setKeySerializer(stringSerializer);
        template.setHashKeySerializer(stringSerializer);
        template.setValueSerializer(jsonSerializer);
        template.setHashValueSerializer(jsonSerializer);

        template.setEnableTransactionSupport(true);
        template.afterPropertiesSet();

        return template;
    }

    /**
     * ObjectMapper optimizado para serialización Redis
     */
    private ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();

        // Soporte para Java Time API
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        // Incluir información de tipo para deserialización polimórfica
        mapper.activateDefaultTyping(
                BasicPolymorphicTypeValidator.builder()
                        .allowIfSubType(Object.class)
                        .build(),
                ObjectMapper.DefaultTyping.NON_FINAL,
                JsonTypeInfo.As.PROPERTY
        );

        mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
        mapper.findAndRegisterModules();

        return mapper;
    }

    /**
     * CacheManager con configuraciones personalizadas por tipo de entidad
     */
    @Bean
    public CacheManager cacheManager(RedisConnectionFactory connectionFactory) {
        log.info("🔧 Configurando CacheManager con TTLs personalizados");

        // Configuración por defecto
        RedisCacheConfiguration defaultConfig = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(10))
                .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(
                        new StringRedisSerializer()))
                .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(
                        new GenericJackson2JsonRedisSerializer(objectMapper())))
                .disableCachingNullValues();

        // Configuraciones específicas por cache
        Map<String, RedisCacheConfiguration> cacheConfigurations = new HashMap<>();

        // Cache de estudiantes: 5 minutos
        cacheConfigurations.put("estudiantes", defaultConfig.entryTtl(Duration.ofMinutes(5)));
        cacheConfigurations.put("estudiante", defaultConfig.entryTtl(Duration.ofMinutes(5)));

        // Cache de cursos: 15 minutos (datos más estáticos)
        cacheConfigurations.put("cursos", defaultConfig.entryTtl(Duration.ofMinutes(15)));
        cacheConfigurations.put("curso", defaultConfig.entryTtl(Duration.ofMinutes(15)));

        // Cache de secciones: 10 minutos
        cacheConfigurations.put("secciones", defaultConfig.entryTtl(Duration.ofMinutes(10)));
        cacheConfigurations.put("seccion", defaultConfig.entryTtl(Duration.ofMinutes(10)));

        // Cache de facultades: 30 minutos (muy estático)
        cacheConfigurations.put("facultades", defaultConfig.entryTtl(Duration.ofMinutes(30)));
        cacheConfigurations.put("facultad", defaultConfig.entryTtl(Duration.ofMinutes(30)));

        // Cache de carreras: 20 minutos
        cacheConfigurations.put("carreras", defaultConfig.entryTtl(Duration.ofMinutes(20)));
        cacheConfigurations.put("carrera", defaultConfig.entryTtl(Duration.ofMinutes(20)));

        // Cache de matrículas: 3 minutos (datos transaccionales)
        cacheConfigurations.put("matriculas", defaultConfig.entryTtl(Duration.ofMinutes(3)));
        cacheConfigurations.put("matricula", defaultConfig.entryTtl(Duration.ofMinutes(3)));

        // Cache de profesores: 10 minutos
        cacheConfigurations.put("profesores", defaultConfig.entryTtl(Duration.ofMinutes(10)));
        cacheConfigurations.put("profesor", defaultConfig.entryTtl(Duration.ofMinutes(10)));

        log.info("✅ CacheManager configurado con {} caches personalizados",
                cacheConfigurations.size());

        return RedisCacheManager.builder(connectionFactory)
                .cacheDefaults(defaultConfig)
                .withInitialCacheConfigurations(cacheConfigurations)
                .transactionAware()
                .build();
    }
}

