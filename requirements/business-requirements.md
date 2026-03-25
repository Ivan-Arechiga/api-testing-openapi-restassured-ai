# Business Requirements - ReqRes API

## Contexto de Negocio
ReqRes es un mock API REST utilizado para demostrar flujos de prueba de aceptación en sistemas de gestión de usuarios y recursos. El sistema simula operaciones CRUD (Create, Read, Update, Delete) sobre entidades de usuarios y recursos con soporte básico de autenticación.

## Alcance Funcional

### 1. Gestión de Usuarios (User Management)
- **Listar usuarios:** Obtener lista paginada de usuarios existentes
- **Crear usuario:** Registrar nuevas entradas de usuario con nombre y puesto de trabajo
- **Obtener usuario individual:** Consultar detalles de un usuario específico
- **Actualizar usuario:** Modificar información de usuario (PUT/PATCH)
- **Eliminar usuario:** Remover un usuario del sistema

### 2. Gestión de Recursos (Resources)
- **Listar recursos:** Obtener lista paginada de recursos (colores, años, códigos Pantone)
- **Obtener recurso individual:** Consultar detalles de un recurso específico

### 3. Autenticación
- **Login:** Autenticarse con correo y contraseña
- **Registro:** Registrar nuevo usuario en el sistema

## Reglas de Negocio Críticas

### Usuarios
| Regla | Descripción | Impacto |
|-------|-------------|--------|
| **Nombre obligatorio** | El campo `name` es requerido en creación/actualización | Rechazar requests sin nombre |
| **Puesto obligatorio** | El campo `job` es requerido en creación | Rechazar requests sin descripción de trabajo |
| **ID único generado** | El servidor genera automáticamente `id` en respuestas | Validar presencia de ID en responses de POST |
| **Paginación por defecto** | Listings retornan página 1 si no se especifica `page` | Verificar `page`, `per_page`, `total`, `total_pages` |
| **Timestamp creación** | Respuesta incluye `createdAt` con timestamp ISO 8601 | Validar formato de fecha |
| **Validación de email** | En login/register, email debe ser válido | Testing de formatos inválidos |

### Recursos
| Regla | Descripción | Impacto |
|-------|-------------|--------|
| **ID único** | Cada recurso tiene un ID numérico único | Validar en GET individual |
| **Propiedades fijas** | Recursos incluyen: id, name, year, color, pantone_value | Validar schema completo |
| **Sin permisos de modificación** | Resources son solo lectura (GET) | No aplicar POST/PUT/DELETE |

### Autenticación
| Regla | Descripción | Impacto |
|-------|-------------|--------|
| **Token en respuesta** | Login exitoso retorna `token` | Validar presencia y no-vacío |
| **Credenciales requeridas** | Email y password obligatorios | Rechazar requests incompletos |
| **Credenciales válidas** | email: `eve.holt@reqres.in`, password: `cityslicka` | Usar en tests positivos |
| **Fallos sin token** | Login fallido no debe retornar token | Validar respuesta de error |

## Restricciones Técnicas
- **Base URL:** `https://reqres.in/api`
- **Content-Type:** `application/json`
- **Métodos soportados:** GET, POST, PUT, PATCH, DELETE
- **Timeouts:** Esperar respuesta en < 5 segundos
- **Rate limiting:** Sin restricción en ambiente de pruebas públicas
- **Autenticación:** No requiere headers de auth adicionales (token en body de respuesta)

## Validaciones Esperadas

### Status Codes
- `200 OK` - GET, PUT, PATCH exitosos
- `201 Created` - POST de creación exitoso
- `204 No Content` - DELETE exitoso
- `400 Bad Request` - Payload inválido
- `404 Not Found` - Recurso inexistente
- `500 Internal Server Error` - Error del servidor

### Campos obligatorios por operación
| Operación | Campo | Tipo | Restricciones |
|-----------|-------|------|---|
| GET /users | (ninguno) | - | Solo `page` opcional |
| POST /users | `name`, `job` | string | minLength: 1, maxLength: 100 |
| PUT /users/{id} | `name`, `job` | string | Igual que POST |
| PATCH /users/{id} | Al menos uno | string | Igual que POST |
| Login | `email`, `password` | string | Email válido, pwd > 0 chars |
| Register | `email`, `password` | string | Email válido, pwd > 5 chars |

## Criterios de Importancia Operacional

### Alta Prioridad (Must Have)
✅ CRUD completo de usuarios  
✅ Validación de status codes (200, 201, 204, 400, 404)  
✅ Autenticación exitosa (login)  
✅ Paginación en listados  

### Media Prioridad (Should Have)
⚠️ Validación de respuestas vacías  
⚠️ Campos inválidos en requests  
⚠️ Login con credenciales fallidas  
⚠️ Recursos (lectura)  

### Baja Prioridad (Nice to Have)
ℹ️ Edge cases (muy largos strings)  
ℹ️ Valores especiales (null, undefined)  
ℹ️ Paralelización de requests  
