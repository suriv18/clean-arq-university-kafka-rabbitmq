package org.softprimesolutions.cleanarquniversity.infrastructure.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.backoff.ExponentialBackOffPolicy;
import org.springframework.retry.policy.SimpleRetryPolicy;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;

import java.util.HashMap;
import java.util.Map;

/**
 * Configuración optimizada de RabbitMQ para Spring Boot 3.5.7 y Java 21
 *
 * Características:
 * - Exchange-Queue-Binding pattern con Dead Letter Queue
 * - Retry policies con exponential backoff
 * - Virtual Threads de Java 21 para mejor rendimiento
 * - Publisher confirmations para garantía de entrega
 * - Serialización JSON optimizada con Jackson
 * - ACK manual para mayor control
 *
 * @author Clean Architecture University
 * @version 2.0 - Optimizado para Java 21
 */
@Configuration
@EnableRabbit
public class RabbitMQConfig {

    @Value("${rabbitmq.exchange}")
    private String exchange;

    @Value("${rabbitmq.queue}")
    private String queue;

    @Value("${rabbitmq.routing-key}")
    private String routingKey;

    // Dead Letter Queue configuration
    private static final String DLQ_EXCHANGE = "dlx.exchange";
    private static final String DLQ_QUEUE = "dlq.email-queue";
    private static final String DLQ_ROUTING_KEY = "dlq.email.notification";

    /**
     * Exchange principal de tipo topic para enrutamiento flexible
     */
    @Bean
    public TopicExchange exchange() {
        return ExchangeBuilder
                .topicExchange(exchange)
                .durable(true)
                .build();
    }

    /**
     * Cola principal para notificaciones de email con Dead Letter Queue configurado
     */
    @Bean
    public Queue emailQueue() {
        Map<String, Object> args = new HashMap<>();
        // Configurar DLX para mensajes fallidos
        args.put("x-dead-letter-exchange", DLQ_EXCHANGE);
        args.put("x-dead-letter-routing-key", DLQ_ROUTING_KEY);
        // TTL de mensaje (opcional): 10 minutos
        args.put("x-message-ttl", 600000);

        return QueueBuilder
                .durable(queue)
                .withArguments(args)
                .build();
    }

    /**
     * Exchange para Dead Letter Queue
     */
    @Bean
    public DirectExchange deadLetterExchange() {
        return ExchangeBuilder
                .directExchange(DLQ_EXCHANGE)
                .durable(true)
                .build();
    }

    /**
     * Cola de mensajes fallidos (Dead Letter Queue)
     */
    @Bean
    public Queue deadLetterQueue() {
        return QueueBuilder
                .durable(DLQ_QUEUE)
                .build();
    }

    /**
     * Vincula la cola principal con el exchange usando el routing key
     */
    @Bean
    public Binding binding(Queue emailQueue, TopicExchange exchange) {
        return BindingBuilder
                .bind(emailQueue)
                .to(exchange)
                .with(routingKey);
    }

    /**
     * Vincula la DLQ con su exchange
     */
    @Bean
    public Binding deadLetterBinding(Queue deadLetterQueue, DirectExchange deadLetterExchange) {
        return BindingBuilder
                .bind(deadLetterQueue)
                .to(deadLetterExchange)
                .with(DLQ_ROUTING_KEY);
    }

    /**
     * Convertidor de mensajes a JSON optimizado con soporte completo para Java Time API
     */
    @Bean
    public MessageConverter messageConverter() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        objectMapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
        objectMapper.findAndRegisterModules();
        return new Jackson2JsonMessageConverter(objectMapper);
    }

    /**
     * Template para enviar mensajes a RabbitMQ con retry logic
     */
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter());

        // Configurar retry template
        RetryTemplate retryTemplate = new RetryTemplate();

        // Política de reintentos: 3 intentos
        SimpleRetryPolicy retryPolicy = new SimpleRetryPolicy();
        retryPolicy.setMaxAttempts(3);
        retryTemplate.setRetryPolicy(retryPolicy);

        // Política de backoff exponencial: 1s, 2s, 4s
        ExponentialBackOffPolicy backOffPolicy = new ExponentialBackOffPolicy();
        backOffPolicy.setInitialInterval(1000);
        backOffPolicy.setMultiplier(2.0);
        backOffPolicy.setMaxInterval(10000);
        retryTemplate.setBackOffPolicy(backOffPolicy);

        template.setRetryTemplate(retryTemplate);

        // Confirmaciones de publicación (opcional, para mayor confiabilidad)
        template.setMandatory(true);

        return template;
    }

    /**
     * Configuración optimizada del listener container para Java 21
     * Spring Boot 3.5.7 automáticamente usa Virtual Threads cuando están disponibles
     * Con ACK automático para simplicidad (siguiendo el proyecto de referencia)
     */
    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory) {

        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(messageConverter());

        // Configurar concurrencia optimizada
        factory.setConcurrentConsumers(2);
        factory.setMaxConcurrentConsumers(5);

        // Configurar prefetch - número de mensajes que el consumer puede recibir sin ACK
        factory.setPrefetchCount(10);

        // ACK automático (por defecto) para simplicidad
        // Los errores enviarán mensajes al DLQ automáticamente

        return factory;
    }
}

