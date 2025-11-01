# 🎓 Clean Architecture + DDD - Sistema Universitario

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue.svg)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker-Ready-blue.svg)](https://www.docker.com/)

Proyecto de ejemplo que implementa **Clean Architecture** y **Domain-Driven Design (DDD)** para un sistema de gestión universitaria.

## ✅ Estado: COMPLETO Y FUNCIONAL

**Última Actualización: 2025-10-31**

El proyecto ha sido completamente implementado y está listo para usar:
- ✅ **Arquitectura Clean completa** (Domain, Application, Infrastructure)
- ✅ **DDD implementado correctamente** con agregados, value objects y domain services
- ✅ **Base de datos PostgreSQL sincronizada** con el modelo de dominio
- ✅ **7 Application Services funcionales** con 40+ Use Cases implementados
- ✅ **5 Controllers REST** completamente operativos
- ✅ **27 Endpoints disponibles** (24 funcionales, 3 pendientes)
- ✅ **Optimistic Locking eliminado** para simplificar
- ✅ **Seguridad JWT deshabilitada temporalmente** para facilitar pruebas
- ✅ **Tests unitarios** para Use Cases principales
- ✅ **Documentación completa de API** con ejemplos en Postman
- ✅ **Docker Compose** configurado para desarrollo

---

## 📥 Para Principiantes: Cómo Clonar y Ejecutar

### Prerrequisitos

Antes de comenzar, asegúrate de tener instalado:

- ✅ **Git** - [Descargar aquí](https://git-scm.com/downloads)
- ✅ **Java 21** - [Descargar JDK 21](https://www.oracle.com/java/technologies/downloads/#java21)
- ✅ **Docker Desktop** (opcional pero recomendado) - [Descargar aquí](https://www.docker.com/products/docker-desktop)
- ✅ **Maven** (incluido con el proyecto via mvnw)

### Paso 1: Clonar el Repositorio

Abre tu terminal o línea de comandos y ejecuta:

```bash
# Clonar el repositorio
git clone https://gitlab.com/mijael18/clean-arquitecture-ddd-university.git

# Entrar al directorio del proyecto
cd clean-arquitecture-ddd-university
```

### Paso 2: Verificar Java

Verifica que tienes Java 21 instalado:

```bash
java -version
```

Deberías ver algo como: `java version "21.0.x"`

### Paso 3: Levantar la Base de Datos

**Con Docker (Recomendado):**

```bash
# Iniciar PostgreSQL con Docker Compose
docker-compose up -d

# Verificar que está corriendo
docker-compose ps
```

**Sin Docker:**

1. Instala PostgreSQL 16 en tu computadora
2. Crea la base de datos:
   ```bash
   psql -U postgres -c "CREATE DATABASE university_db;"
   ```
3. Ejecuta los scripts de inicialización:
   ```bash
   psql -U postgres -d university_db -f src/main/resources/db/init.sql
   psql -U postgres -d university_db -f src/main/resources/db/data.sql
   ```

### Paso 4: Ejecutar la Aplicación

```bash
# Compilar y ejecutar (en Windows)
mvnw.cmd clean spring-boot:run

# Compilar y ejecutar (en Mac/Linux)
./mvnw clean spring-boot:run
```

La aplicación se iniciará en: `http://localhost:8080/university-api`

### Paso 5: Probar que Funciona

Abre tu navegador y visita:

- **Health Check**: http://localhost:8080/university-api/actuator/health
- **Swagger UI**: http://localhost:8080/university-api/swagger-ui.html

Si ves la documentación de la API, ¡felicidades! 🎉 El proyecto está funcionando correctamente.

### Paso 6: Probar un Endpoint

Puedes probar creando un estudiante con **curl** o **Postman**:

```bash
curl -X POST http://localhost:8080/university-api/api/estudiantes \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Juan",
    "apellido": "Pérez",
    "tipoDocumento": "DNI",
    "numeroDocumento": "12345678",
    "email": "juan.perez@example.com",
    "fechaNacimiento": "2000-01-15"
  }'
```

### 🆘 Solución de Problemas Comunes

| Problema | Solución |
|----------|----------|
| **Puerto 8080 ocupado** | Cambia el puerto en `application.yml`: `server.port: 8081` |
| **Puerto 5432 ocupado** | Cambia el puerto en `docker-compose.yaml`: `"5433:5432"` |
| **Error de conexión a BD** | Verifica que Docker esté corriendo: `docker ps` |
| **Java no encontrado** | Asegúrate de tener Java 21 en tu PATH |
| **Maven no encontrado** | Usa `mvnw.cmd` (Windows) o `./mvnw` (Mac/Linux) |

### 🛑 Detener la Aplicación

Para detener todo:

```bash
# Detener la aplicación Spring Boot
# Presiona Ctrl+C en la terminal donde está corriendo

# Detener Docker Compose
docker-compose down
```

---

## 🚀 Resumen Rápido (Para Usuarios Avanzados)

Si ya tienes experiencia, estos son los comandos esenciales:

```bash
# Clonar
git clone https://gitlab.com/mijael18/clean-arquitecture-ddd-university.git
cd clean-arquitecture-ddd-university

# Levantar BD y ejecutar
docker-compose up -d
mvn clean spring-boot:run
```

Accede a: http://localhost:8080/university-api/swagger-ui.html

### 🌐 Acceder a la API
- **Base URL**: `http://localhost:8080/university-api`
- **Health Check**: `http://localhost:8080/university-api/actuator/health`
- **Swagger UI**: `http://localhost:8080/university-api/swagger-ui.html`

### 🔓 Modo Desarrollo
La seguridad JWT está **temporalmente deshabilitada** para facilitar las pruebas. No necesitas token de autenticación para acceder a los endpoints.

---

## 🐳 Docker Compose

### Comandos Útiles

```bash
# Iniciar servicios en segundo plano
docker-compose up -d

# Ver logs de todos los servicios
docker-compose logs -f

# Ver estado de los contenedores
docker-compose ps

# Detener servicios (sin eliminar volúmenes)
docker-compose stop

# Detener y eliminar contenedores
docker-compose down

# Detener y eliminar contenedores + volúmenes (⚠️ borra datos)
docker-compose down -v

# Acceder al contenedor de PostgreSQL
docker-compose exec postgres psql -U postgres -d university_db

# Ver las tablas creadas
docker-compose exec postgres psql -U postgres -d university_db -c "\dt"
```

### Datos Persistentes

Los datos de PostgreSQL se almacenan en un volumen Docker (`postgres_data`), por lo que **no se pierden** cuando detienes el contenedor.

Para **resetear completamente la base de datos**:

```bash
# 1. Detener y eliminar todo (incluyendo volúmenes)
docker-compose down -v

# 2. Volver a levantar
docker-compose up -d
```

---

## 📋 Descripción

Sistema universitario completo que gestiona:

| Módulo | Funcionalidad | Estado |
|--------|---------------|--------|
| 👨‍🎓 **Estudiantes** | Registro, consulta, cambio de carrera, graduación | ✅ Completo |
| 👨‍🏫 **Profesores** | Gestión de docentes, especialidades y disponibilidad | ✅ Completo |
| 🏛️ **Facultades** | Estructura organizacional de la universidad | ✅ Completo |
| 🎓 **Carreras** | Programas académicos por facultad | ✅ Completo |
| 📚 **Cursos** | Catálogo de cursos con créditos y prerrequisitos | ✅ Completo |
| 📋 **Secciones** | Horarios, aulas, cupos y asignación de profesores | ✅ Completo |
| 📝 **Matrículas** | Proceso de matrícula con validaciones | ⚠️ Parcial |

---

## 🌐 API REST Endpoints

### 📊 Resumen de Endpoints

| Módulo | Base Path | Endpoints | Estado |
|--------|-----------|-----------|--------|
| 🔐 **Autenticación** | `/api/auth` | 2 | ✅ Funcional |
| 👨‍🎓 **Estudiantes** | `/api/estudiantes` | 6 | ✅ Funcional |
| 👨‍🏫 **Profesores** | `/api/profesores` | 3 | ✅ Funcional |
| 🏛️ **Facultades** | `/api/facultades` | 3 | ✅ Funcional |
| 🎓 **Carreras** | `/api/carreras` | 3 | ✅ Funcional |
| 📚 **Cursos** | `/api/cursos` | 3 | ✅ Funcional |
| 📋 **Secciones** | `/api/secciones` | 3 | ✅ Funcional |
| 📝 **Matrículas** | `/api/matriculas` | 4 | ⚠️ 1 funcional |
| **TOTAL** | - | **27** | **24 operativos** |

### 🚀 Ejemplos de Uso

#### Crear un Estudiante
```bash
POST http://localhost:8080/university-api/api/estudiantes
Content-Type: application/json

{
  "nombre": "Juan",
  "apellido": "Pérez",
  "tipoDocumento": "DNI",
  "numeroDocumento": "12345678",
  "email": "juan.perez@example.com",
  "fechaNacimiento": "2000-01-15"
}
```

📖 **Ver documentación completa en**: [ENDPOINTS_POSTMAN.md](ENDPOINTS_POSTMAN.md)

---

## 🛠️ Stack Tecnológico

| Componente | Tecnología | Versión |
|------------|-----------|---------|
| **Framework** | Spring Boot | 3.5.6 |
| **Lenguaje** | Java | 21 |
| **Base de Datos** | PostgreSQL | 16 |
| **ORM** | Spring Data JPA | 3.5.x |
| **Seguridad** | Spring Security + JWT | 6.5.x |
| **Build** | Maven | 3.9+ |
| **Contenedores** | Docker + Docker Compose | - |

---

## 📚 Documentación

### 🚀 Para Empezar
- 📘 **[ENDPOINTS_POSTMAN.md](ENDPOINTS_POSTMAN.md)** ⭐ - Guía completa de API con ejemplos
- 📗 **[postman/](postman/)** - Colección de Postman lista para importar
- 📕 **[DOCKER_GUIDE.md](DOCKER_GUIDE.md)** - Guía de dockerización

---

## ✅ Estado de Implementación

### Completado ✅
- [x] **Modelo de dominio completo** con DDD (7 entidades principales)
- [x] **Value Objects** con validaciones
- [x] **Agregados correctamente definidos** (5 Aggregate Roots)
- [x] **40+ Use Cases implementados** en 7 Application Services
- [x] **Repositorios JPA completos** con adaptadores hexagonales
- [x] **5 Controllers REST funcionales** con 24 endpoints operativos
- [x] **Documentación completa de API** con Postman
- [x] **Docker Compose** configurado y funcional

---

## 📧 Información del Proyecto

**Organización**: Soft Prime Solutions  
**Proyecto**: Clean Architecture University System  
**Última actualización**: 2025-10-31

---

⭐ **Si este proyecto te resultó útil, considera darle una estrella!**

🚀 **Happy Coding!**

