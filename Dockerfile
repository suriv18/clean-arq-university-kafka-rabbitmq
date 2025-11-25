# ========================================================================
# Dockerfile Multi-stage Optimizado para Clean Architecture University
# Spring Boot 3.5.7 | Java 21 con Virtual Threads
# ========================================================================

# ========================================================================
# Stage 1: Build con Maven
# ========================================================================
FROM maven:3.9-eclipse-temurin-21 AS build

LABEL maintainer="Clean Architecture University"
LABEL description="Build stage para aplicación Spring Boot 3.5.7"

WORKDIR /app

# Copiar archivos de configuración de Maven primero (para aprovechar cache de Docker)
COPY pom.xml .
COPY mvnw .
COPY .mvn .mvn

# Hacer el wrapper ejecutable
RUN chmod +x mvnw

# Descargar dependencias (esta capa se cachea si pom.xml no cambia)
RUN mvn dependency:go-offline -B || true

# Copiar código fuente
COPY src ./src

# Compilar y empaquetar la aplicación
# -DskipTests: salta tests para build más rápido (ejecutar tests en CI/CD)
# -B: batch mode, menos verbose
# -T 1C: build paralelo usando 1 thread por core
RUN mvn clean package -DskipTests -B -T 1C

# ========================================================================
# Stage 2: Runtime optimizado con JRE
# ========================================================================
FROM eclipse-temurin:21-jre-alpine

LABEL maintainer="Clean Architecture University"
LABEL description="Clean Architecture University Application con Java 21"
LABEL version="2.0"

WORKDIR /app

# Instalar herramientas útiles para debugging (opcional, comentar en producción)
RUN apk add --no-cache curl wget

# Crear usuario no-root para seguridad
RUN addgroup -S spring && adduser -S spring -G spring

# Crear directorio para logs
RUN mkdir -p /app/logs && chown spring:spring /app/logs

# Cambiar a usuario no-root
USER spring:spring

# Copiar JAR desde la etapa de build
COPY --from=build --chown=spring:spring /app/target/*.jar app.jar

# Exponer puerto de la aplicación
EXPOSE 8080

# Health check para Docker
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
    CMD wget --no-verbose --tries=1 --spider http://localhost:8080/university-api/actuator/health || exit 1

# Variables de entorno optimizadas para Java 21 y contenedores
ENV JAVA_OPTS="-Xms512m -Xmx768m \
    -XX:+UseZGC \
    -XX:+UseStringDeduplication \
    -XX:+OptimizeStringConcat \
    -Djava.security.egd=file:/dev/./urandom \
    -Dspring.backgroundpreinitializer.ignore=true"

# Comando de inicio optimizado
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]

# ========================================================================
# NOTAS:
# - Virtual Threads habilitados automáticamente en Java 21
# - ZGC: Garbage Collector de baja latencia para mejor rendimiento
# - String Deduplication: Reduce uso de memoria
# - Health check configurado para Kubernetes/Docker Swarm
# ========================================================================

