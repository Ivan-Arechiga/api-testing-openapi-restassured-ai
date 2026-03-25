# Prompts para Generación de Test Cases por IA

## Contexto General
Este documento contiene prompts diseñados para que un LLM (ChatGPT, Claude, etc.) genere casos de prueba automatizados basados en la especificación OpenAPI del ReqRes API. Los prompts están estructurados para obtener cobertura de casos positivos, negativos y edge.

---

## Prompt 1: Casos Positivos (Happy Path)

### Instrucción
```
Eres un expert QA engineer especializado en pruebas de API REST. 
Basándote en la especificación OpenAPI proporcionada, genera casos de prueba POSITIVOS para los siguientes endpoints:

**Endpoints a probar:**
1. GET /users?page=1
2. POST /users (crear usuario)
3. GET /users/{id}
4. PUT /users/{id} (actualizar usuario)
5. PATCH /users/{id} (actualización parcial)
6. DELETE /users/{id}
7. POST /login
8. GET /resources

**Requisitos para cada caso:**
- Summary: Descripción breve del caso
- Operation: Endpoint HTTP (ej: GET /users/{id})
- Method: HTTP method (GET, POST, PUT, PATCH, DELETE)
- Request: Payload exacto o parámetros
- Expected Status: Status code esperado
- Expected Response: Validaciones de respuesta (schema, campos presentes)
- Priority: Alta/Media/Baja
- Type: Positive/Negative/Edge

**Genera casos considerando:**
- Happy path con datos válidos
- Diferentes páginas en listados
- Timestamps en responses de creación
- Validación de IDs autogenerados

Formato: JSON con estructura clara.
```

### Salida Esperada (Ejemplo formato)
```json
[
  {
    "id": "TC_001",
    "summary": "Get first page of users successfully",
    "operation": "GET /users",
    "method": "GET",
    "request": {
      "params": {"page": 1}
    },
    "expected_status": 200,
    "expected_response": {
      "fields": ["page", "per_page", "total", "total_pages", "data"],
      "data_structure": "Array of User objects with id, email, first_name, last_name, avatar"
    },
    "priority": "Alta",
    "type": "Positive"
  }
]
```

---

## Prompt 2: Casos Negativos (Validaciones y Errores)

### Instrucción
```
Eres un expert QA engineer especializado en pruebas de seguridad y validación de API.
Genera casos de prueba NEGATIVOS para detectar errores, rechazos de payload inválido y errores de validación.

**Endpoints críticos:**
1. POST /users (creación)
2. PUT /users/{id}
3. PATCH /users/{id}
4. POST /login
5. POST /register
6. GET /users/{id} con ID inexistente

**Tipos de casos negativos a generar:**
- Payload incompleto (missing required fields)
- Campos vacíos (empty strings)
- Tipos de dato incorrectos
- Valores fuera de rango
- ID inexistente
- Credenciales inválidas

**Especificaciones:**
- Para POST /users: omitir "name" o "job"
- Para POST /login: omitir email o password; enviar credenciales inválidas (eve.holt@reqres.in con password inválida)
- Para GET /users/{id}: usar ID 999 (inexistente)
- Para PUT/PATCH: enviar payloads vacíos

Formato: JSON con estructura clara.
Status codes esperados: 400, 404, 500
```

---

## Prompt 3: Edge Cases (Casos Límite)

### Instrucción
```
Eres un expert QA engineer especializado en edge cases y stress testing.
Genera casos de prueba EDGE para identificar comportamiento en límites y condiciones extremas.

**Casos a considerar:**
1. Strings muy largos (>1000 caracteres) en campos name/job
2. Strings muy cortos (1 carácter)
3. Caracteres especiales en payloads (acentos, émojis, símbolos)
4. Números negativos en page
5. Página fuera de rango (ej: page=9999)
6. IDs de usuario en extremos (ID=1, ID=999999)
7. Ordenamiento de resultados
8. Paginación (verificar que per_page está respetado)

**Expected behavior:**
- Validar si la API rechaza strings > límite
- Verificar que la paginación mantiene consistencia
- Confirmar que caracteres especiales se manejan correctamente
- Comprobar que IDs fuera de rango retornan 404

Formato: JSON con estructura clara.
```

---

## Prompt 4: Flujos Críticos de Negocio

### Instrucción
```
Eres QA Lead responsable de casos de negocio críticos.
Genera test cases que demuestren FLUJOS END-TO-END críticos:

**Flujo 1: Complete User Lifecycle**
- Crear usuario → Obtenerlo → Actualizarlo → Eliminarlo
- Validaciones: Status codes, datos persistidos, timestamps updateados

**Flujo 2: Authentication Flow**
- Registrar usuario → Login → Verificar token retornado

**Flujo 3: Listing y Paginación**
- Obtener página 1 → Página 2 → Validar que datos son diferentes
- Validación: page, per_page, total_pages incrementan correctamente

**Flujo 4: Partial Update (PATCH) vs Full Update (PUT)**
- Crear usuario con name="John" job="dev"
- PATCH solo name="Jane" → Verificar que job se mantiene
- PUT nombre="Jack" sin job → Verificar comportamiento

Formato: JSON con estructura que incluya: flujo_nombre, pasos_secuenciales, validaciones, expected_result
```

---

## Prompt 5: Clasificación y Priorización

### Instrucción
```
Clasifica los casos de prueba generados según:

**PRIORIDAD (P0 > P1 > P2):**
- P0 (Crítica): CRUD básico, autenticación, validaciones de payload
- P1 (Alta): Paginación, actualización parcial, listados
- P2 (Media): Edge cases, caracteres especiales
- P3 (Baja): Stress testing, casos muy extremos

**IMPACTO (si el caso falla):**
- Critical: Sistema no funciona
- High: Feature importante afectada
- Medium: Usabilidad degradada
- Low: Caso raro

**ESFUERZO de automatización:**
- Low: Simple setup, validación directa (ej: GET /users)
- Medium: Requires setup state (ej: POST → GET mismo ID)
- High: Flujos complejos, múltiples endpoints (ej: register → login → CRUD)

Genera matriz de priorización considerando: Criticidad × Impacto / Esfuerzo
```

---

## Instrucciones de Ejecución para Usuario

### Paso 1: Usar el Prompt 1
Copiar el **Prompt 1** y enviarlo a ChatGPT/Claude respecto a la especificación openapi.yaml.
Guardar salida en `generated-testcases-draft.md`.

### Paso 2: Usar el Prompt 2 y 3
Copiar **Prompts 2 y 3** (pueden combinarse) respecto a endpoints críticos.
Agregar casos generados al mismo archivo.

### Paso 3: Usar Prompts 4 y 5
Usar **Prompts 4 y 5** para flujos de negocio y priorización.
Consolidar en `mapping-ai-to-implementation.md`.

### Paso 4: Revisión Manual (QA Lead)
- Revisar redundancias en casos generados
- Filtrar casos imposibles o contradictorios
- Priorizar según reglas de negocio
- Mapear a clases de test

---

## Notas
- Los prompts son **iterativos**: se pueden refinar basándose en respuestas anteriores
- Incluir **business-requirements.md** como contexto en los prompts para mejores resultados
- Los LLMs tienden a generar **demasiados casos**: filtrar y consolidar es crítico
- **Reproducibilidad**: Guardar prompts exactos y respuestas para auditoría y reproducción
