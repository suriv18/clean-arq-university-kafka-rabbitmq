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

## 🚀 Inicio Rápido

### Opción 1: Con Docker Compose (⭐ Recomendado)

```bash
# 1. Levantar PostgreSQL con Docker Compose
docker-compose up -d

# 2. Verificar que PostgreSQL está corriendo
docker-compose ps

# 3. Compilar y ejecutar la aplicación
mvn clean spring-boot:run

# Detener los contenedores cuando termines
docker-compose down
```

### Opción 2: Sin Docker

```bash
# 1. Crear la base de datos PostgreSQL
psql -U postgres -c "CREATE DATABASE university_db;"

# 2. Ejecutar scripts SQL de inicialización
psql -U postgres -d university_db -f src/main/resources/db/init.sql
psql -U postgres -d university_db -f src/main/resources/db/data.sql

# 3. Ejecutar la aplicación
mvn spring-boot:run
```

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

