# 🧪 Guía de Pruebas con Postman - Verificación IDs Long

## 📦 Importar Colección en Postman

### Paso 1: Abrir Postman
1. Abre Postman en tu computadora
2. Click en **Import** (botón arriba a la izquierda)
3. Arrastra el archivo: `CleanArchUniversity.postman_collection.json`
4. O click en **Upload Files** y selecciona el archivo

### Paso 2: Verificar Variables
La colección tiene estas variables configuradas:
- `baseUrl`: `http://localhost:8080/university-api`
- `estudianteId`: Se autocompleta al crear un estudiante
- `matriculaId`: Se autocompleta al crear una matrícula

---

## 🚀 Ejecutar Tests en Orden

### ✅ FASE 1: Tests de Estudiantes (IDs Long)

#### 1.1 Crear Estudiante
- **Carpeta**: "1. ESTUDIANTES - Tests IDs Long"
- **Request**: "✅ Test 1.1: Crear Estudiante"
- **Click**: Send

**✅ Tests Automáticos que se ejecutan:**
- ✅ Status code es 201
- ✅ ID es un número (Long), NO string
- ✅ Guarda el ID automáticamente

**Resultado Esperado:**
```json
{
  "id": 1,  // ← Debe ser NÚMERO
  "nombre": "Juan",
  "apellido": "Pérez",
  "email": "juan.perez@test.com",
  "activo": true
}
```

#### 1.2 Buscar por ID
- **Request**: "✅ Test 1.2: Buscar Estudiante por ID Long"
- **Click**: Send

**✅ Tests Automáticos:**
- ✅ Status code es 200
- ✅ ID es Long
- ✅ No hay errores de conversión

#### 1.3 Listar Estudiantes
- **Request**: "✅ Test 1.3: Listar Estudiantes"
- **Click**: Send

**✅ Tests Automáticos:**
- ✅ Todos los IDs son Long

#### 1.4 Crear Segundo Estudiante
- **Request**: "✅ Test 1.4: Crear Segundo Estudiante"
- **Click**: Send

---

### ✅ FASE 2: Tests de Matrículas (FKs Long)

#### 2.1 Crear Matrícula
- **Carpeta**: "2. MATRÍCULAS - Tests FKs Long"
- **Request**: "✅ Test 2.1: Crear Matrícula con IDs Long"
- **Click**: Send

**✅ Tests Automáticos:**
- ✅ ID de matrícula es Long
- ✅ estudianteId es Long (FK)
- ✅ seccionId es Long (FK)

**Resultado Esperado:**
```json
{
  "id": 1,              // ← NÚMERO Long
  "estudianteId": 1,    // ← NÚMERO Long (FK)
  "seccionId": 1,       // ← NÚMERO Long (FK)
  "estado": "PENDIENTE",
  "costo": 1500.00
}
```

---

### ✅ FASE 3: Tests de Gestión Académica

#### 3.1 Reporte de Ocupación
- **Carpeta**: "3. GESTIÓN ACADÉMICA - Tests Long"
- **Request**: "✅ Test 3.1: Reporte de Ocupación"
- **Click**: Send

---

## 📊 Ver Resultados de Tests

### En cada request:
1. Click en **Send**
2. Ve a la pestaña **Test Results** (abajo)
3. Verás algo como:

```
✅ Status code es 201
✅ ID es un número tipo Long
✅ Response tiene estructura correcta

PASS | 3 tests passed
```

### Si algo falla:
```
❌ ID es un número tipo Long
   AssertionError: expected 'string' to equal 'number'
```

---

## 🎯 Verificaciones Clave

### ✅ IDs deben ser NÚMEROS, NO strings

**✅ CORRECTO:**
```json
{
  "id": 1,
  "estudianteId": 5
}
```

**❌ INCORRECTO:**
```json
{
  "id": "1",
  "estudianteId": "5"
}
```

---

## 🏃 Ejecutar TODOS los Tests Automáticamente

### Opción 1: Collection Runner
1. Click derecho en la colección "Clean Architecture University"
2. Click en **Run collection**
3. Selecciona todos los requests
4. Click en **Run Clean Architecture...**
5. Ve los resultados en tiempo real

### Opción 2: Ejecutar uno por uno
- Ejecuta cada request manualmente
- Revisa los Test Results de cada uno

---

## 📋 Checklist de Verificación

Después de ejecutar todos los tests:

- [ ] ✅ Test 1.1: Crear Estudiante → PASS
- [ ] ✅ Test 1.2: Buscar por ID → PASS
- [ ] ✅ Test 1.3: Listar Estudiantes → PASS
- [ ] ✅ Test 1.4: Crear Segundo Estudiante → PASS
- [ ] ✅ Test 2.1: Crear Matrícula con FKs Long → PASS
- [ ] ✅ Test 3.1: Reporte de Ocupación → PASS

### Si TODOS pasan: 🎉
**¡La migración de Integer a Long está COMPLETA y FUNCIONAL!**

### Si alguno falla: 🔍
1. Revisa el mensaje de error en Test Results
2. Verifica los logs de la aplicación
3. Revisa el Response Body

---

## 🐛 Troubleshooting

### Error: "Cannot connect to localhost:8080"
**Solución**: Asegúrate de que la aplicación está ejecutándose
```bash
.\mvnw spring-boot:run
```

### Error: "404 Not Found"
**Solución**: Verifica que la URL base sea correcta
- Debe ser: `http://localhost:8080/university-api`
- No: `http://localhost:8080`

### Error en Test: "expected 'string' to equal 'number'"
**Solución**: Hay un problema con la serialización JSON
- Revisa los DTOs Response
- Verifica que los IDs sean Long, no String

### Error: "No message available"
**Solución**: Puede que falten datos en la BD
- Verifica que haya datos iniciales
- Crea las entidades necesarias primero

---

## 📝 Logs Esperados en Consola

Mientras ejecutas los tests, deberías ver en la consola:

```
✅ Hibernate: insert into estudiante (...) values (?, ?, ?, ...)
✅ Hibernate: select * from estudiante where estudiante_id=?
✅ Sin ClassCastException
✅ Sin NumberFormatException
```

---

## 🎉 ÉXITO

Si todos los tests pasan, significa que:
- ✅ Todos los IDs se manejan como Long
- ✅ No hay conversiones Integer/Long erróneas
- ✅ Los DTOs están correctamente configurados
- ✅ La base de datos persiste correctamente
- ✅ Los endpoints REST funcionan perfectamente

**¡La migración está COMPLETA! 🚀**

---

## 📞 Contacto y Soporte

Si encuentras algún problema:
1. Revisa los logs de la aplicación
2. Verifica que todos los archivos estén actualizados
3. Asegúrate de usar Java 21
4. Verifica la conexión a PostgreSQL

**¡Buena suerte con las pruebas!** 🧪✨

