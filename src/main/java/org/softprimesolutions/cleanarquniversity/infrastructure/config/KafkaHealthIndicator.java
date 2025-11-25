package org.softprimesolutions.cleanarquniversity.infrastructure.config;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.DescribeClusterResult;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.kafka.core.KafkaAdmin;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * Health Indicator personalizado para Kafka
 * Verifica la conectividad con el cluster de Kafka
 */
@Slf4j
@Component
public class KafkaHealthIndicator implements HealthIndicator {

    private final KafkaAdmin kafkaAdmin;

    public KafkaHealthIndicator(KafkaAdmin kafkaAdmin) {
        this.kafkaAdmin = kafkaAdmin;
    }

    @Override
    public Health health() {
        AdminClient adminClient = null;
        try {
            adminClient = AdminClient.create(kafkaAdmin.getConfigurationProperties());
            DescribeClusterResult clusterDescription = adminClient.describeCluster();

            // Timeout de 5 segundos para obtener info del cluster
            String clusterId = clusterDescription.clusterId().get(5, TimeUnit.SECONDS);
            int nodeCount = clusterDescription.nodes().get(5, TimeUnit.SECONDS).size();

            return Health.up()
                    .withDetail("clusterId", clusterId)
                    .withDetail("nodeCount", nodeCount)
                    .withDetail("bootstrapServers", kafkaAdmin.getConfigurationProperties().get("bootstrap.servers"))
                    .build();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.warn("Kafka health check interrupted: {}", e.getMessage());
            return Health.down()
                    .withDetail("error", "Interrupted: " + e.getMessage())
                    .withDetail("bootstrapServers", kafkaAdmin.getConfigurationProperties().get("bootstrap.servers"))
                    .build();
        } catch (Exception e) {
            log.warn("Kafka health check failed: {}", e.getMessage());
            return Health.down()
                    .withDetail("error", e.getMessage())
                    .withDetail("bootstrapServers", kafkaAdmin.getConfigurationProperties().get("bootstrap.servers"))
                    .build();
        } finally {
            if (adminClient != null) {
                adminClient.close();
            }
        }
    }
}

