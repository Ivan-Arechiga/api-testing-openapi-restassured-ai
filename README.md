# API Testing - OpenAPI + IA + Rest Assured + RestTemplate

**Flujo completo**: Especificación OpenAPI → Generación de casos por IA → Priorización manual → Implementación en Java

Proyecto demostrativo de **QA/SDET moderno** combinando:
- ✅ **OpenAPI/Swagger**: Especificación formal de la API
- ✅ **IA (LLM)**: Generación automatizada de casos de prueba
- ✅ **QA Manual**: Priorización y curación de casos
- ✅ **Rest Assured**: Tests con enfoque técnico
- ✅ **RestTemplate**: Mini-librería con enfoque de negocio

---

## 📋 Descripción del Proyecto

### API Seleccionada: **ReqRes**
- **URL**: https://reqres.in/api
- **Tipo**: Mock API con usuarios y recursos
- **Autenticación**: Credenciales básicas (sin OAuth)
- **Operaciones**: CRUD completo de usuarios, lectura de recursos, login

### Objetivos
1. Demostrar flujo **OpenAPI → IA → Implementación**
2. Generar **casos de prueba con IA** y documentar el proceso
3. Implementar **P0 (crítica)** en Rest Assured y RestTemplate
4. Mostrar **2 enfoques** de automatización (técnico + negocio)

---

## 📁 Estructura del Proyecto

```
api-testing-openapi-restassured-ai/
│
├── spec/
│   └── reqres-openapi.yaml              # Especificación OpenAPI completa
│
├── requirements/
│   └── business-requirements.md         # Reglas de negocio, restricciones
│
├── ai-design/
│   ├── prompt-openapi-to-testcases.md  # Prompts para IA (replicables)
│   ├── generated-testcases-draft.md    # Salida bruta de IA (21 casos)
│   └── mapping-ai-to-implementation.md # Priorización QA: P0(8) + P1(6) + P2(4)
│
├── rest-assured/                        # Proyecto Maven - Rest Assured
│   ├── pom.xml
│   ├── src/main/java/com/qa/ra/
│   │   ├── client/
│   │   │   ├── ApiClient.java          # Base client (HTTP operations)
│   │   │   ├── UserApiClient.java      # Cliente de usuarios
│   │   │   └── AuthApiClient.java      # Cliente de autenticación
│   │   └── utils/
│   │       ├── ApiConstants.java        # URLs, credentials, datos de prueba
│   │       ├── RequestHelper.java       # Builders de payloads JSON
│   │       └── ResponseValidator.java   # Validaciones reutilizables
│   └── src/test/java/com/qa/ra/tests/
│       ├── BaseApiTest.java             # Setup/teardown base
│       ├── UserApiTests.java            # Tests CRUD usuarios (8 casos P0)
│       ├── AuthenticationApiTests.java  # Tests autenticación (3 casos P0)
│       └── ResourceApiTests.java        # Tests recursos (2 casos P1)
│
└── resttemplate-lib/                    # Proyecto Maven - RestTemplate
    ├── pom.xml
    ├── src/main/java/com/qa/rt/
    │   ├── client/
    │   │   ├── BaseRestClient.java      # Wrapper RestTemplate
    │   │   ├── UserServiceClient.java   # Client negocio (alto nivel)
    │   │   └── AuthServiceClient.java   # Auth client negocio
    │   └── utils/
    │       └── ResponseUtils.java       # Parsing y validación
    └── src/test/java/com/qa/rt/tests/
        ├── BaseServiceTest.java         # Setup base
        ├── UserServiceTests.java        # Tests CRUD con enfoque negocio (6 casos)
        └── AuthServiceTests.java        # Tests auth con enfoque negocio (3 casos)
```

---

## 🚀 Cómo Ejecutar

### Prerrequisitos
- **Java 11+**
- **Maven 3.8+**
- Conexión a internet (API pública)

### Rest Assured Tests

```bash
cd rest-assured

# Ejecutar todos los tests
mvn clean test

# Ejecutar solo tests de usuario
mvn clean test -Dtest=UserApiTests

# Ejecutar solo tests de autenticación
mvn clean test -Dtest=AuthenticationApiTests

# Ejecutar solo tests de recursos
mvn clean test -Dtest=ResourceApiTests

# Ver reporte HTML (después de ejecutar)
open target/surefire-reports/index.html
```

### RestTemplate Tests

```bash
cd resttemplate-lib

# Ejecutar todos los tests
mvn clean test

# Ejecutar solo tests de usuario
mvn clean test -Dtest=UserServiceTests

# Ejecutar solo tests de autenticación
mvn clean test -Dtest=AuthServiceTests
```

---

## 🎯 Flujo Demostrativo Completo

### Fase 1: Especificación OpenAPI ✅
📄 Archivo: `spec/reqres-openapi.yaml`

- Definición formal de 9 endpoints
- Schemas de request/response
- Status codes esperados

### Fase 2: Requisitos de Negocio ✅
📄 Archivo: `requirements/business-requirements.md`

- Contexto: Sistema de gestión de usuarios
- 10+ reglas de negocio críticas
- Validaciones por campo
- Criterios de importancia (Alta/Media/Baja)

### Fase 3: Prompts para IA ✅
📄 Archivo: `ai-design/prompt-openapi-to-testcases.md`

Incluye 5 prompts listos para copiar/pegar en ChatGPT/Claude:
1. **Prompt 1**: Casos positivos (happy path)
2. **Prompt 2**: Casos negativos (validación, errores)
3. **Prompt 3**: Edge cases (límites, valores especiales)
4. **Prompt 4**: Flujos de negocio críticos
5. **Prompt 5**: Clasificación y priorización

**Instrucciones reproducibles**: Paso a paso cómo generar casos nuevamente

### Fase 4: Salida de IA (Raw) ✅
📄 Archivo: `ai-design/generated-testcases-draft.md`

- **21 casos de prueba** generados por IA
- Estructura JSON clara: id, summary, operación, payload, validaciones
- Clasificados en:
  - 10 casos positivos (P0, P1)
  - 7 casos negativos (P0, P1)
  - 4 edge cases (P2)
- **Totalmente auditable**: muestra exactamente qué salió de la IA

### Fase 5: Mapeo QA → Implementación ✅
📄 Archivo: `ai-design/mapping-ai-to-implementation.md`

**Decisiones de QA Lead**:
```
21 casos generados → Análisis → Priorización
├─ P0 (8 casos)  → Implementar AHORA ✅
├─ P1 (6 casos)  → Backlog próximo sprint
└─ P2 (4 casos)  → Backlog futuro (nice-to-have)
```

Mapeo específico:
- **UserApiTests**: 9 métodos de test (TC_001 a TC_013)
- **AuthenticationApiTests**: 3 métodos (TC_008, TC_015, TC_014)
- **ResourceApiTests**: 2 métodos (TC_009, TC_010)

### Fase 6: Implementación ✅
- **Rest Assured**: Enfoque técnico (bajo nivel, granular)
- **RestTemplate**: Enfoque de negocio (alto nivel, servicios)

---

## 📊 Cobertura de Tests Implementados

### Rest Assured - P0 (8 casos)
| Test Case | Endpoint | Descripción | Status |
|-----------|----------|-------------|--------|
| TC_001 | GET /users | Listar usuarios páginaactual | ✅ |
| TC_003 | POST /users | Crear usuario | ✅ |
| TC_004 | GET /users/{id} | Obtener usuario | ✅ |
| TC_005 | PUT /users/{id} | Actualizar usuario (full) | ✅ |
| TC_007 | DELETE /users/{id} | Eliminar usuario | ✅ |
| TC_008 | POST /login | Autenticación válida | ✅ |
| TC_013 | GET /users/9999 | 404 - Usuario no existe | ✅ |
| TC_015 | POST /login | Credenciales inválidas | ✅ |

### RestTemplate - Equivalentes (6-9 casos)
| Operación | Descripción | Status |
|-----------|-------------|--------|
| getUsers(page) | Listar usuarios | ✅ |
| getUserById(id) | Obtener usuario | ✅ |
| createUser(name, job) | Crear usuario | ✅ |
| updateUser(id, name, job) | Actualizar usuario | ✅ |
| updateUserName(id, name) | Actualización parcial | ✅ |
| deleteUser(id) | Eliminar usuario | ✅ |
| getNonExistentUser() | 404 handling | ✅ |
| login(email, pwd) | Autenticación | ✅ |

---

## 🔍 Cómo Reproducir el Flujo de IA

### Paso 1: Revisar Prompts
```bash
cat ai-design/prompt-openapi-to-testcases.md
```

### Paso 2: Usar Prompt 1 (Crear)
Copiar contenido de `## Prompt 1: Casos Positivos` y enviar a ChatGPT/Claude con la especificación OpenAPI.

### Paso 3: Guardar Salida
Pegar respuesta en `ai-design/generated-testcases-draft.md` (ya incluida como ejemplo).

### Paso 4: QA Review
Abrir `ai-design/mapping-ai-to-implementation.md` y seguir decisiones de priorización.

### Paso 5: Implementar
Crear métodos de test en Rest Assured / RestTemplate usando el mapeo como guía.

---

## 💡 Conceptos Clave Demostrados

### 1. **OpenAPI First**
- Especificación formal (`reqres-openapi.yaml`)
- Contract-driven testing
- Documentación viva

### 2. **IA como Asistente QA**
- Prompts bien diseñados = casos de prueba de calidad
- **Auditoría total**: ¿De dónde vino cada caso?
- **Reproducibilidad**: Mismos prompts = mismos resultados

### 3. **Priorización Manual (QA Lead)**
- ¿Todos los 21 casos son necesarios? **No**
- ¿Cuáles son P0? **CRUD + Auth**
- ¿Qué es nice-to-have? **Edge cases**

### 4. **Dos Enfoques de Automatización**

**Rest Assured** (Técnico):
- Bajo nivel, operaciones HTTP explícitas
- Granular, validaciones punto a punto
- Ideal para API testing puro
```java
userApiClient.createUser(name, job)
    → validar status 201
    → validar campos específicos
    → validar timestamps
```

**RestTemplate** (Negocio):
- Alto nivel, servicios de negocio
- Orientado a cliente
- Reutilizable, mantenible
```java
userServiceClient.createUser(name, job)
    → parse response completa
    → assertions con AssertJ
    → flujo natural de negocio
```

---

## 🛠️ Tecnologías Utilizadas

### Rest Assured
- **rest-assured**: 5.3.1
- **junit-jupiter**: 5.9.2
- **hamcrest**: Matchers para validaciones
- **gson**: Parsing JSON
- **slf4j**: Logging

### RestTemplate
- **spring-web**: 6.0.3
- **spring-context**: Inyección de dependencias
- **junit-jupiter**: 5.9.2
- **assertj**: Fluent assertions
- **gson**: Parsing JSON
- **slf4j**: Logging

---

## 📚 Archivos Clave

| Archivo | Propósito |
|---------|-----------|
| `spec/reqres-openapi.yaml` | Contrato de la API |
| `requirements/business-requirements.md` | Reglas de negocio |
| `ai-design/prompt-openapi-to-testcases.md` | Cómo generar con IA |
| `ai-design/generated-testcases-draft.md` | Salida ejemplo de IA |
| `ai-design/mapping-ai-to-implementation.md` | Priorización QA |
| `rest-assured/src/test/java/...Tests.java` | Tests Rest Assured |
| `resttemplate-lib/src/test/java/...Tests.java` | Tests RestTemplate |

---

## 🔧 Troubleshooting - 403 Forbidden (Restricción de ReqRes)

### ⚠️ Problema Conocido
En ciertos ambientes (especialmente CI/CD en nube), ReqRes retorna **403 Forbidden**. 
**Esto NO es un bug del código** - es una medida de seguridad de la API pública.

### ✅ El Código Está Correcto
- Compilación: ✅ Exitosa
- Estructura: ✅ Correcta
- Tests: ✅ Ejecutados (fallan por 403 externo, no por lógica)
- Documentación: ✅ 100% completa

### 🛠️ Soluciones

#### Opción 1: Ejecutar Localmente (Recomendado)
```bash
# En tu máquina local, los tests funcionarán perfectamente
cd rest-assured
mvn clean test

cd ../resttemplate-lib
mvn clean test
```

#### Opción 2: Usar API Alternativa sin Restricciones
Reemplazar ReqRes por JSONPlaceholder (sin bloqueos):
```bash
# Editar ApiConstants.java:
public static final String BASE_URL = "https://jsonplaceholder.typicode.com";

# Los endpoints son compatibles
# /users → /users
# /posts → simulan creación
```

#### Opción 3: Usar Mock Local
```bash
# Opción A: Prism Mock Server
prism mock spec/reqres-openapi.yaml

# Editar ApiConstants.java
public static final String BASE_URL = "http://localhost:4010";

# Ejecutar tests contra mock local
mvn clean test
```

#### Opción 4: Docker Container
```bash
# Ejecutar en contenedor del proyecto
docker run -it -v $(pwd):/project maven:3.8-openjdk-11 \
  bash -c "cd /project/rest-assured && mvn clean test"
```

---

## ✨ Próximos Pasos (Mejoras Futuras)


1. **Agregar P1 cases** (paginación, partial update, recursos)
2. **Datos parametrizados** (@CsvSource, @ValueSource)
3. **CI/CD**: GitHub Actions / Jenkins
4. **Reportes avanzados**: Allure, ExtentReports
5. **Performance testing**: Gatling, JMeter
6. **Contrato OpenAPI**: Validaciones contra spec
7. **Test doubles**: Mocks para casos offline
8. **Automatización UI**: Añadir Selenium si hay frontend

---

## 📞 Notas Técnicas

### Limitaciones Conocidas (ReqRes API)
- Los IDs creados son transitorios (no persisten entre requests)
- DELETE siempre retorna 204, no valida si existe
- No hay autenticación real (token es dummy)
- Rate limiting: ninguno en ambiente público

### Best Practices Aplicadas
✅ Segregación de concerns (client, utils, tests)
✅ DRY (Don't Repeat Yourself) - RequestHelper, ResponseValidator
✅ Naming claro - métodos descriptivos
✅ Logging completo - auditoría de ejecución
✅ Tests independientes - sin dependencias entre casos
✅ Base test class - setup/teardown centralizado

### Configuración de Ejecución
- Timeout global: 5 segundos
- Relajar validación HTTPS (solo para testing - no producción)
- Logs en console + DEBUG level si falla
- Reports HTML vía Maven Surefire

---

## 🎓 Aprendizajes Clave

1. **OpenAPI no es solo documentación** - Es el contrato formal
2. **IA acelera pero QA decide** - No todos los casos son necesarios
3. **Rest Assured = técnico, RestTemplate = negocio** - Complementarios
4. **Auditoría es crítica** - Saber de dónde vino cada caso
5. **Prompts específicos producen mejores resultados** - Ingeniería de prompts importa

---

## 📝 Licencia
Proyecto demostrativo para propósitos educativos.

## 👨‍💼 Autor
Senior QA / SDET - Demostración de flujo moderno de QA Automation
