# 📋 ENDPOINTS API - CLEAN ARCHITECTURE UNIVERSITY

**Base URL:** `http://localhost:8080`

---

## 🔐 1. AUTENTICACIÓN (`/api/auth`)

### 1.1 Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```
**Response:**
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "username": "admin",
  "roles": ["ROLE_ADMIN"]
}
```

### 1.2 Obtener Usuario Actual
```http
GET /api/auth/me
```

---

## 👨‍🎓 2. ESTUDIANTES (`/api/estudiantes`)

### 2.1 Crear Estudiante
```http
POST /api/estudiantes
Authorization: Bearer {token}
Content-Type: application/json
⚠️ **Nota:** No necesitas el header `Authorization` (seguridad deshabilitada)

{
  "nombre": "Juan",
  "apellido": "Pérez",
  "tipoDocumento": "DNI",
  "numeroDocumento": "12345678",
  "email": "juan.perez@example.com",
  "fechaNacimiento": "2000-01-15"
}
```

### 2.2 Registro Completo (con evento)
```http
POST /api/estudiantes/registro-completo
Authorization: Bearer {token}
Content-Type: application/json

{
  "nombre": "María",
  "apellido": "García",
  "tipoDocumento": "DNI",
  "numeroDocumento": "87654321",
  "email": "maria.garcia@example.com",
  "fechaNacimiento": "1999-05-20"
}
```

### 2.3 Buscar por ID
```http
GET /api/estudiantes/{id}
Authorization: Bearer {token}
```

### 2.4 Listar Activos
```http
GET /api/estudiantes
Authorization: Bearer {token}
```

### 2.5 Cambiar Carrera
```http
PUT /api/estudiantes/{id}/cambiar-carrera
Authorization: Bearer {token}
Content-Type: application/json

{
  "nuevaCarreraId": 2
}
```

### 2.6 Graduar Estudiante
```http
POST /api/estudiantes/{id}/graduar
Authorization: Bearer {token}
```

---

## 👨‍🏫 3. PROFESORES (`/api/profesores`)

### 3.1 Crear Profesor
```http
POST /api/profesores
Authorization: Bearer {token}
Content-Type: application/json

{
  "nombre": "Carlos",
  "apellido": "Rodríguez",
  "tipoDocumento": "DNI",
  "numeroDocumento": "11223344",
  "email": "carlos.rodriguez@example.com",
  "especialidad": "Ingeniería de Software",
  "gradoAcademico": "DOCTOR"
}
```

### 3.2 Buscar por ID
```http
GET /api/profesores/{id}
Authorization: Bearer {token}
```

### 3.3 Listar Activos
```http
GET /api/profesores
Authorization: Bearer {token}
```

---

## 🏛️ 4. FACULTADES (`/api/facultades`)

### 4.1 Crear Facultad
```http
POST /api/facultades
Authorization: Bearer {token}
Content-Type: application/json

{
  "nombre": "Facultad de Ingeniería",
  "descripcion": "Facultad de Ingeniería y Tecnología",
  "ubicacion": "Edificio A - Piso 3",
  "decano": "Dr. Alberto Ramírez"
}
```

### 4.2 Buscar por ID
```http
GET /api/facultades/{id}
Authorization: Bearer {token}
```

### 4.3 Listar Activas
```http
GET /api/facultades
Authorization: Bearer {token}
```

---

## 🎓 5. CARRERAS (`/api/carreras`)

### 5.1 Agregar Carrera
```http
POST /api/carreras
Authorization: Bearer {token}
Content-Type: application/json

{
  "facultadId": 1,
  "nombre": "Ingeniería de Sistemas",
  "descripcion": "Carrera profesional de Ingeniería de Sistemas",
  "duracionSemestres": 10,
  "tituloOtorgado": "Ingeniero de Sistemas"
}
```

### 5.2 Buscar por ID
```http
GET /api/carreras/{id}
Authorization: Bearer {token}
```

### 5.3 Listar por Facultad
```http
GET /api/carreras/facultad/{facultadId}
Authorization: Bearer {token}
```

---

## 📚 6. CURSOS (`/api/cursos`)

### 6.1 Crear Curso
```http
POST /api/cursos
Authorization: Bearer {token}
Content-Type: application/json

{
  "carreraId": 1,
  "codigo": "IS101",
  "nombre": "Programación I",
  "descripcion": "Fundamentos de programación",
  "creditos": 4,
  "nivelSemestre": 1
}
```

### 6.2 Buscar por ID
```http
GET /api/cursos/{id}
Authorization: Bearer {token}
```

### 6.3 Listar por Carrera
```http
GET /api/cursos/carrera/{carreraId}
Authorization: Bearer {token}
```

---

## 📋 7. SECCIONES (`/api/secciones`)

### 7.1 Agregar Sección
```http
POST /api/secciones
Authorization: Bearer {token}
Content-Type: application/json

{
  "cursoId": 1,
  "profesorId": 1,
  "codigo": "IS101-A",
  "capacidadMaxima": 30,
  "anio": 2024,
  "semestre": "1",
  "aula": "A-201",
  "horario": "08:00-10:00",
  "dias": "LU-MI-VI"
}
```

### 7.2 Buscar por ID
```http
GET /api/secciones/{id}
Authorization: Bearer {token}
```

### 7.3 Listar por Curso
```http
GET /api/secciones/curso/{cursoId}
Authorization: Bearer {token}
```

---

## 📝 8. MATRÍCULAS (`/api/matriculas`)

### 8.1 Crear Matrícula
```http
POST /api/matriculas
Authorization: Bearer {token}
Content-Type: application/json

{
  "estudianteId": 1,
  "seccionId": 1
}
```
⚠️ **Nota:** Este endpoint está marcado como `NOT_IMPLEMENTED` (501)

### 8.2 Crear Matrícula con Pago
```http
POST /api/matriculas/con-pago
Authorization: Bearer {token}
Content-Type: application/json

{
  "matriculaCommand": {
    "estudianteId": 1,
    "seccionId": 1
  },
  "pagoCommand": {
    "monto": 1500.00,
    "metodoPago": "TARJETA"
  }
}
```
⚠️ **Nota:** Este endpoint está marcado como `NOT_IMPLEMENTED` (501)

### 8.3 Anular Matrícula
```http
PUT /api/matriculas/{id}/anular
Authorization: Bearer {token}
```

### 8.4 Cerrar Periodo de Matrícula
```http
POST /api/matriculas/cerrar-periodo
Authorization: Bearer {token}
Content-Type: application/json

{
  "periodoAcademico": "2024-1"
}
```
⚠️ **Nota:** Este endpoint está marcado como `NOT_IMPLEMENTED` (501)

---

## 🔧 TIPOS DE DOCUMENTO VÁLIDOS

- **DNI**: Documento Nacional de Identidad (8 dígitos)
- **CE**: Carnet de Extranjería (9 dígitos)
- **PAS**: Pasaporte (9 caracteres alfanuméricos)

---

## 🎯 USUARIOS DE PRUEBA

Según el script `data.sql`, los usuarios disponibles son:

| Username | Password | Rol |
### ~~1. Login~~ (NO NECESARIO - Seguridad deshabilitada)
| `admin` | `admin123` | ADMIN |
❌ Ya no necesitas hacer login
✅ Puedes ir directamente al paso 2

## 📊 EJEMPLO DE FLUJO COMPLETO
### 1. Crear Facultad
### 1. Login
```http
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

### 2. Crear Facultad
```http
### 2. Crear Carrera
Authorization: Bearer {token_from_step_1}
POST http://localhost:8080/api/carreras
Content-Type: application/json

  "nombre": "Facultad de Ingeniería",
  "descripcion": "Facultad de Ingeniería y Tecnología"
}
```

### 3. Crear Carrera
```http
### 3. Crear Curso
{
POST http://localhost:8080/api/cursos
Content-Type: application/json

  "nombre": "Ingeniería de Sistemas",
  "duracionSemestres": 10
}
```

### 4. Crear Curso
```http
POST /api/cursos
{
### 4. Crear Profesor
  "codigo": "IS101",
POST http://localhost:8080/api/profesores
Content-Type: application/json

  "creditos": 4,
  "nivelSemestre": 1
}
```

### 5. Crear Profesor
```http
POST /api/profesores
{
  "nombre": "Carlos",
  "apellido": "Rodríguez",
### 5. Crear Sección
  "numeroDocumento": "11223344",
POST http://localhost:8080/api/secciones
Content-Type: application/json

  "especialidad": "Programación",
  "gradoAcademico": "MAGISTER"
}
```

### 6. Crear Sección
```http
POST /api/secciones
{
  "cursoId": 1,
### 6. Crear Estudiante
  "codigo": "IS101-A",
POST http://localhost:8080/api/estudiantes
Content-Type: application/json

  "anio": 2024,
  "semestre": "1"
}
```

### 7. Crear Estudiante
```http
POST /api/estudiantes
{
  "nombre": "Juan",
  "apellido": "Pérez",
  "tipoDocumento": "DNI",
  "numeroDocumento": "12345678",
  "email": "juan@example.com",
### Headers Globales (Simplificado - Sin autenticación)
}
```
---

## ⚙️ CONFIGURACIÓN POSTMAN

### Headers Globales
Content-Type: application/json

~~token: (NO NECESARIO - Seguridad deshabilitada)~~
Authorization: Bearer {{token}}
```

### Variables de Entorno
```
baseUrl: http://localhost:8080
token: (se actualiza después del login)
```

---

## 🚀 CÓDIGOS DE RESPUESTA HTTP

- **200 OK**: Operación exitosa
- **201 CREATED**: Recurso creado exitosamente
- **400 BAD REQUEST**: Datos inválidos
- **401 UNAUTHORIZED**: No autenticado
- **403 FORBIDDEN**: Sin permisos
- **404 NOT FOUND**: Recurso no encontrado
- **409 CONFLICT**: Conflicto (ej: email duplicado)
- **501 NOT IMPLEMENTED**: Funcionalidad pendiente

---

**Fecha:** 2024-10-31  
**Versión:** 1.0  
**Arquitectura:** Clean Architecture + DDD + CQRS

