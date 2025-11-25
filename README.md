# 🎓 Sistema Universitario - Clean Architecture

Sistema de gestión universitaria construido con **Clean Architecture**, **Spring Boot 3.5.7** y **Java 21**.

---

## 📖 ¿Qué hace este proyecto?

Sistema para gestionar:
- **Estudiantes**: Registro, consulta, graduación
- **Cursos y Secciones**: Gestión académica
- **Matrículas**: Inscripción de estudiantes en cursos
- **Notificaciones**: Envío automático de emails vía RabbitMQ
- **Auditoría**: Registro de eventos en Kafka

---

## 🏗️ Arquitectura

### Clean Architecture (Arquitectura Hexagonal)

```
┌─────────────────────────────────────────────────┐
│            INFRASTRUCTURE                        │
│  (Controllers, BD, RabbitMQ, Kafka, Email)      │
└─────────────────┬───────────────────────────────┘
                  │
┌─────────────────▼───────────────────────────────┐
│            APPLICATION                           │
│       (Casos de Uso, DTOs, Servicios)           │
└─────────────────┬───────────────────────────────┘
                  │
┌─────────────────▼───────────────────────────────┐
│              DOMAIN                              │
│    (Entidades, Reglas de Negocio, Eventos)     │
└─────────────────────────────────────────────────┘
```

**Beneficios:**
- ✅ Código desacoplado y testeable
- ✅ Fácil cambiar BD o frameworks
- ✅ Lógica de negocio independiente

---

## 🛠️ Tecnologías

### Backend
- **Java 21** - Lenguaje de programación
- **Spring Boot 3.5.7** - Framework principal
- **PostgreSQL 16** - Base de datos relacional
- **Hibernate/JPA** - ORM para BD

### Mensajería
- **RabbitMQ 3.13** - Cola de mensajes para emails
- **Kafka 7.6** - Event streaming para auditoría
- **Mailtrap** - SMTP para testing de emails

### Infraestructura
- **Docker Compose** - Orquestación de contenedores
- **Redis 7** - Caché distribuido
- **Maven 3.9** - Gestión de dependencias

---

## 📁 Estructura del Proyecto

```
clean-arq-university/
├── src/
│   ├── main/
│   │   ├── java/org/softprimesolutions/cleanarquniversity/
│   │   │   ├── application/          # Casos de uso y DTOs
│   │   │   ├── domain/               # Entidades, Value Objects, Repositorios
│   │   │   └── infrastructure/       # Implementaciones (REST, Messaging, DB)
│   │   └── resources/
│   │       ├── application.yml       # Configuración local
│   │       ├── application-docker.yml # Configuración Docker
│   │       └── db/                   # Scripts SQL
│   └── test/
├── docker-compose.yaml               # Orquestación de servicios
├── Dockerfile                        # Imagen de la aplicación
├── .env                              # Variables de entorno
├── pom.xml                           # Dependencias Maven
└── README.md                         # Este archivo
```

---

## 🚀 Ejecutar el Proyecto (Paso a Paso)

### **Requisitos Previos**
- **Docker Desktop** instalado y en ejecución ([Descargar aquí](https://www.docker.com/products/docker-desktop/))
- **Git** instalado ([Descargar aquí](https://git-scm.com/downloads))
- Java 21 (opcional, si no usas Docker)
- Maven 3.9+ (opcional, si no usas Docker)

---

### **Paso 1: Clonar el Proyecto**

#### **Opción A: Usando Git Bash o Terminal**
```bash
# Navegar a tu carpeta de proyectos
cd C:\AmbDesarrollo
# O en Linux/Mac: cd ~/proyectos

# Clonar el repositorio
git clone https://github.com/suriv18/clean-arq-university-kafka-rabbitmq.git

# Entrar a la carpeta del proyecto
cd clean-arq-university-kafka-rabbitmq
```

#### **Opción B: Usando GitHub Desktop** (Más fácil para principiantes)
1. Descarga **GitHub Desktop**: https://desktop.github.com/
2. Abre GitHub Desktop
3. Click en **File** → **Clone Repository**
4. Pega la URL: `https://github.com/suriv18/clean-arq-university-kafka-rabbitmq.git`
5. Elige la carpeta donde guardar el proyecto
6. Click en **Clone**

#### **Opción C: Descargar ZIP** (Sin Git)
1. Ir a: https://github.com/suriv18/clean-arq-university-kafka-rabbitmq
2. Click en el botón verde **Code**
3. Click en **Download ZIP**
4. Extraer el archivo ZIP en tu carpeta de proyectos
5. Abrir la carpeta extraída en tu terminal o VS Code

> **💡 Tip para principiantes:** Si no tienes Git instalado, usa la Opción C (ZIP). Si quieres aprender Git, usa la Opción A.

---

### **Paso 2: Configurar Mailtrap (Opcional)**

Edita el archivo `.env` con tus credenciales:

```dotenv
MAIL_USERNAME=9cee6fc5cc30d8
MAIL_PASSWORD=63b4a9fe398971
```

> **Nota:** Las credenciales por defecto funcionan para testing.

---

### **Paso 3: Iniciar Servicios con Docker**
```powershell
# Iniciar todos los contenedores
docker-compose up -d

# Ver logs
docker-compose logs -f app
```

**Servicios que se levantan:**

| Servicio | Puerto | Acceso |
|----------|--------|--------|
| **API REST** | 9100 | http://localhost:9100/university-api |
| **Swagger UI** | 9100 | http://localhost:9100/swagger-ui.html |
| **Health Check** | 9100 | http://localhost:9100/actuator/health |
| **PostgreSQL** | 5433 | localhost:5433 (user: postgres, pass: postgres) |
| **RabbitMQ** | 5672 | AMQP: localhost:5672 |
| **RabbitMQ Management** | 15672 | http://localhost:15672 (admin / admin1234) |
| **Kafka** | 29092 | localhost:29092 (host access) |
| **Kafka UI** | 8081 | http://localhost:8081 |
| **Redis** | 6379 | localhost:6379 |

**Tiempo de inicio:** ~40 segundos

---

## 📧 Configuración de Email

**Archivo:** `application.yml` y `.env`

```yaml
spring:
  mail:
    host: sandbox.smtp.mailtrap.io
    port: 2525
    username: 9cee6fc5cc30d8
    password: 63b4a9fe398971
```

**Mailtrap Inbox:** https://mailtrap.io/inboxes

> **Nota:** Las credenciales por defecto funcionan para testing. En producción, cambiar por SMTP real (Gmail, SendGrid, etc.)

---

## 🔑 Credenciales del Sistema

### Base de Datos (PostgreSQL)
- **Host:** localhost:5433
- **Database:** university_db
- **User:** postgres
- **Password:** postgres

### RabbitMQ
- **Management UI:** http://localhost:15672
- **User:** admin
- **Password:** admin1234

### Usuarios de la API (JWT - Deshabilitado por defecto)
- **Admin:** admin / admin123 (ROLE_ADMIN)
- **Estudiante:** estudiante / estudiante123 (ROLE_ESTUDIANTE)
- **Profesor:** profesor / profesor123 (ROLE_PROFESOR)

> **Nota:** La autenticación JWT está deshabilitada para testing. Ver sección "Seguridad" para habilitarla.

---

### **Paso 4: Verificar que Todo Está UP**
```powershell
# Health check
curl http://localhost:9100/actuator/health

# Deberías ver:
# {
#   "status": "UP",
#   "components": {
#     "db": { "status": "UP" },
#     "kafka": { "status": "UP" },
#     "mail": { "status": "UP" },
#     "rabbitmq": { "status": "UP" }
#   }
# }
```

---

### **Paso 5: Probar el Sistema**

#### **Crear una Matrícula**
```powershell
$body = @{
    estudianteId = 1
    seccionId = 1
    costo = 500.00
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:9100/university-api/matriculas" `
                  -Method POST `
                  -Body $body `
                  -ContentType "application/json"
```

**Resultado esperado:**
```json
{
  "id": 1,
  "estudianteId": 1,
  "seccionId": 1,
  "estado": "ACTIVO",
  "costo": 500.00,
  "fechaMatricula": "2025-11-25T01:36:00"
}
```

---

### **Paso 6: Verificar Email (Mailtrap)**

1. Ir a: https://mailtrap.io/inboxes
2. Login con tus credenciales
3. Verás un email: **"Confirmación de Matrícula - Introducción a la Programación"**

---

### **Paso 7: Verificar Auditoría (Kafka)**

1. Abrir Kafka UI: http://localhost:8081
2. Click en **Topics** → `matricula-audit-events`
3. Click en **Messages**
4. Verás el evento JSON con toda la información

---

## 🔄 Flujo de una Matrícula

```
1. POST /matriculas
   ↓
2. MatriculaController recibe petición
   ↓
3. MatriculaApplicationService (caso de uso)
   ↓
4. Validaciones de negocio (dominio)
   ↓
5. Guardar en PostgreSQL
   ↓
6. Crear EstudianteMatriculadoEvent
   ↓
7a. Publicar a RabbitMQ        7b. Publicar a Kafka
    (email-queue)                  (matricula-audit-events)
   ↓                              ↓
8. EmailConsumer recibe         Evento guardado para auditoría
   ↓
9. Enviar email vía Mailtrap
   ↓
10. Email en inbox
```

---

## 📧 Endpoints Principales

### Matrículas
- `POST /university-api/matriculas` - Crear matrícula
- `PUT /university-api/matriculas/{id}/anular` - Anular matrícula
- `GET /university-api/matriculas/{id}` - Consultar matrícula

### Estudiantes
- `POST /university-api/estudiantes` - Crear estudiante
- `GET /university-api/estudiantes/{id}` - Buscar por ID
- `POST /university-api/estudiantes/{id}/graduar` - Graduar

### Cursos
- `POST /university-api/cursos` - Crear curso
- `GET /university-api/cursos` - Listar cursos

**Documentación completa:**
- Swagger UI: http://localhost:9100/swagger-ui.html
- `EJEMPLOS_MATRICULA_JSON.md` - Ejemplos de payloads
- `ENDPOINTS_CON_MENSAJERIA.md` - Endpoints con RabbitMQ/Kafka

---

## 🐳 Comandos Docker Útiles

```powershell
# Iniciar
docker-compose up -d

# Detener
docker-compose down

# Ver logs
docker-compose logs -f app

# Rebuild
docker-compose up -d --build

# Ver estado
docker-compose ps

# Reiniciar solo la app
docker-compose restart app

# Ver logs de BD
docker-compose logs postgres

# Entrar a PostgreSQL
docker-compose exec postgres psql -U postgres -d university_db
```

---

## 🔍 Troubleshooting

### Error: "Port already in use"
```powershell
# Ver qué usa el puerto 9100
netstat -ano | findstr :9100

# Matar el proceso
taskkill /PID <PID> /F
```

### Error: "Cannot connect to database"
```powershell
# Verificar que PostgreSQL está UP
docker-compose ps

# Ver logs de PostgreSQL
docker-compose logs postgres
```

### Email no llega
```powershell
# Verificar consumidores RabbitMQ
curl -u admin:admin1234 http://localhost:15672/api/queues/%2F/email-queue

# Ver logs de email consumer
docker-compose logs app | Select-String "Email"
```

### Kafka sin mensajes
```powershell
# Listar topics
docker-compose exec kafka kafka-topics --bootstrap-server localhost:9092 --list

# Ver logs de Kafka publisher
docker-compose logs app | Select-String "KAFKA"
```

---

## 📊 Monitoreo

### RabbitMQ Management
- **URL:** http://localhost:15672
- **User:** admin
- **Pass:** admin1234

### Kafka UI
- **URL:** http://localhost:8081

### Actuator (Spring Boot)
- **Health:** http://localhost:9100/actuator/health
- **Metrics:** http://localhost:9100/actuator/metrics

---

## 🔐 Seguridad

**IMPORTANTE:** Por defecto, la seguridad está **deshabilitada** para testing.

Para habilitar JWT en producción, edita `SecurityConfig.java`:

```java
// Cambiar de:
.authorizeHttpRequests(auth -> auth.anyRequest().permitAll())

// A:
.authorizeHttpRequests(auth -> auth
    .requestMatchers("/api/auth/**").permitAll()
    .anyRequest().authenticated()
)
```

---

## 📚 Documentación Adicional

- **EJEMPLOS_MATRICULA_JSON.md** - Payloads de ejemplo
- **ENDPOINTS_CON_MENSAJERIA.md** - Endpoints con RabbitMQ/Kafka
- **MESSAGING_README.md** - Configuración de mensajería
- **prueba-final-con-logs.ps1** - Script de prueba completo
- **diagnostico-email.ps1** - Diagnóstico de emails

---

## ⚡ Quick Start (Resumen)

```powershell
# 1. Iniciar servicios
docker-compose up -d

# 2. Verificar health (esperar 30s)
curl http://localhost:9100/actuator/health

# 3. Crear matrícula
$body = '{"estudianteId": 1, "seccionId": 1, "costo": 500.00}'
Invoke-RestMethod -Uri "http://localhost:9100/university-api/matriculas" `
                  -Method POST -Body $body -ContentType "application/json"

# 4. Ver email: https://mailtrap.io/inboxes
# 5. Ver Kafka: http://localhost:8081
```

---

## 👨‍💻 Desarrollo

Desarrollado como parte del curso de **Arquitectura de Software - TECSUP**

**Versión:** 2.0  
**Java:** 21  
**Spring Boot:** 3.5.7

---

## 📄 Licencia

Este proyecto es de uso educativo.

¡Listo para ejecutar! 🚀

