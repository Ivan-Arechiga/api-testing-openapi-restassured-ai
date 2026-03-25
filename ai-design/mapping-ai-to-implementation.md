# Mapping: AI Generated → Implementation

## Contexto
Este documento consolida la **salida en bruto de la IA** (generated-testcases-draft.md), aplica **criterios de QA Lead**, y mapea casos seleccionados a **clases de test** reales.

Proceso:
1. Revisar 21 casos generados
2. Aplicar filtros: viabilidad, criticidad, esfuerzo
3. Priorizar para Sprint actual (P0, P1 inicialemente)
4. Mapear a clases Java y métodos
5. Asignar responsabilidades técnicas

---

## Fase 1: Análisis y Priorización

### Consolidación de Casos (Deduplicación)

| ID Original | Observación | Decisión |
|-------------|------|----------|
| TC_001, TC_002 | Ambos GET /users pero página diferente | Mantener TC_001 (base) + TC_002 (paginación) |
| TC_004, TC_010 | Mismo patrón GET {id} en diferentes recursos | Mantener ambas (diferentes endpoints) |
| TC_005, TC_006 | PUT vs PATCH - CRÍTICO diferenciar | Mantener ambas |

### Análisis POR PRIORIDAD

#### 🔴 **P0 - Crítica (Sprint CURRENT)**
Casos que **DEBEN** implementarse:

| ID | Test Case | Razón | Esfuerzo | Viabilidad |
|----|-----------|-------|----------|-----------|
| TC_001 | List Users | API base, lista sin params | Low | ✅ |
| TC_003 | Create User | CRUD básico | Low | ✅ |
| TC_004 | Get User by ID | CRUD básico | Low | ✅ |
| TC_005 | Update User (PUT) | CRUD básico | Low | ✅ |
| TC_007 | Delete User | CRUD básico | Low | ✅ |
| TC_008 | Login (valid) | Auth core | Low | ✅ |
| TC_013 | Get NonExistent | Validación error | Low | ✅ |
| TC_015 | Login (wrong pwd) | Auth validation | Low | ✅ |

**Total P0:** 8 casos → **Sprint Actual**

#### 🟡 **P1 - Alta (Sprint NEXT)**
Casos importantes pero no urgentes:

| ID | Test Case | Razón | Esfuerzo |
|----|-----------|-------|----------|
| TC_002 | List Users Page 2 | Paginación | Low |
| TC_006 | Partial Update (PATCH) | Diferencia del PUT | Low |
| TC_009 | Get Resources | API secundaria | Low |
| TC_010 | Get Resource by ID | API secundaria | Low |
| TC_011 | Create - Missing Name | Validación | Low |
| TC_014 | Login - Invalid Email | Validación | Low |

**Total P1:** 6 casos → **Sprint NEXT (Stack de backlog)**

#### 🟢 **P2 - Baja (Backlog - Nice to have)**
Edge cases:

| ID | Test Case | Razón | Esfuerzo |
|----|-----------|-------|----------|
| TC_018 | Long Name | Edge | Low |
| TC_019 | Page Out of Range | Edge | Low |
| TC_020 | Empty Strings | Edge | Low |
| TC_021 | Special Characters | Edge | Low |

**Total P2:** 4 casos → **Backlog futuro**

#### ❌ **Descartados o Fusionados**

| ID | Razón |
|----|-------|
| TC_012 | Comportamiento incierto, ReqRes puede aceptar job vacío |
| TC_016 | Redundante con TC_015 (auth validation) |
| TC_017 | Similar a TC_013 (404 para recurso inexistente) |

---

## Fase 2: Mapeo a Clases Java

### Estructura de Tests - Rest Assured

```
rest-assured/src/test/java/com/qa/ra/tests/
├── BaseApiTest.java                    # Clase base con setup
├── UserApiTests.java                   # TC_001, TC_003, TC_004, TC_005, TC_007, TC_013
├── AuthenticationApiTests.java         # TC_008, TC_015
└── ResourceApiTests.java               # TC_009, TC_010
```

### Detalle de Mapeo

#### **UserApiTests.java** (P0 y P1 relacionadas a Users)

| Método | Test Case | HTTP | Endpoint | Aserciones |
|--------|-----------|------|----------|-----------|
| `testListUsersFirstPage()` | TC_001 | GET | /users | status 200, page=1, data.length>0 |
| `testListUsersSecondPage()` | TC_002 | GET | /users?page=2 | status 200, page=2, data != page1 |
| `testCreateUserSuccessfully()` | TC_003 | POST | /users | status 201, id != null, createdAt present |
| `testGetUserById()` | TC_004 | GET | /users/1 | status 200, id=1, email present |
| `testUpdateUserFull()` | TC_005 | PUT | /users/2 | status 200, name/job updated |
| `testUpdateUserPartial()` | TC_006 | PATCH | /users/2 | status 200, partial update applied |
| `testDeleteUser()` | TC_007 | DELETE | /users/2 | status 204, empty body |
| `testGetNonExistentUser()` | TC_013 | GET | /users/9999 | status 404 |
| `testCreateUserMissingName()` | TC_011 | POST | /users | status 400, error message |

#### **AuthenticationApiTests.java** (P0 Auth)

| Método | Test Case | HTTP | Endpoint | Aserciones |
|--------|-----------|------|----------|-----------|
| `testLoginSuccessfully()` | TC_008 | POST | /login | status 200, token != null |
| `testLoginWrongPassword()` | TC_015 | POST | /login | status 400, no token |
| `testLoginInvalidEmail()` | TC_014 | POST | /login | status 400, error message |

#### **ResourceApiTests.java** (P1 Resources)

| Método | Test Case | HTTP | Endpoint | Aserciones |
|--------|-----------|------|----------|-----------|
| `testListResources()` | TC_009 | GET | /resources | status 200, data array |
| `testGetResourceById()` | TC_010 | GET | /resources/1 | status 200, resource properties |

---

## Fase 3: Detalle de Implementación

### Sprint ACTUAL - P0 Cases (8 test cases)

**Objetivo:** Demostrar flujo CRUD básico + autenticación

#### Clasificación por Complejidad

| Dificultad | Casos | Estimación |
|-----------|-------|-----------|
| 🟢 Simple (5-10 min) | TC_001, TC_004, TC_008, TC_013 | 4 casos |
| 🟡 Medio (10-20 min) | TC_003, TC_005, TC_007 | 3 casos |
| 🟠 Complejo (20+ min) | TC_015 | 1 caso |

**Total Estimado:** ~2 horas de implementación + testing

#### Justificación de Selección P0

1. **TC_001** (List Users)
   - ✅ Valida que API responde
   - ✅ Base para otros tests
   - ⚡ Esfuerzo mínimo

2. **TC_003** (Create User)
   - ✅ Demuestra POST y generación de ID
   - ✅ Crítico para otros flujos
   - ⚡ Bajo esfuerzo

3. **TC_004** (Get User by ID)
   - ✅ Valida GET con path parameters
   - ✅ Parte de CRUD
   - ⚡ Simple

4. **TC_005** (Update - PUT)
   - ✅ Demuestra PUT completo
   - ✅ Necesario para flujos E2E
   - ⚡ Bajo-medio esfuerzo

5. **TC_007** (Delete User)
   - ✅ Completa el CRUD
   - ✅ Cleanup importante en tests
   - ⚡ Simple

6. **TC_008** (Login)
   - ✅ Core de seguridad
   - ✅ Token en respuesta
   - ⚡ Bajo esfuerzo

7. **TC_013** (204 Not Found)
   - ✅ Validación de error
   - ✅ Manejo de HTTP status codes
   - ⚡ Simple

8. **TC_015** (Auth Fail)
   - ✅ Validación de auth
   - ✅ Manejo de credenciales inválidas
   - ⚡ Bajo-medio esfuerzo

---

### Sprint NEXT - P1 Cases (6 test cases)

Agregarse después de P0 validado:

- TC_002: Paginación avanzada
- TC_006: PATCH (diferencia con PUT)
- TC_009, TC_010: Resources (lectura)
- TC_011: Validación (missing field)
- TC_014: Validación (invalid email)

---

## Fase 4: Convenciones de Nombres

### Métodos de Test

```java
// BASE: test[Operación][Entidad][Escenario][Resultado]

// Ejemplos:
testListUsersFirstPage()                    // TC_001
testCreateUserSuccessfully()                // TC_003
testGetUserByIdSuccessfully()               // TC_004
testUpdateUserFullWithPut()                 // TC_005
testUpdateUserPartialWithPatch()            // TC_006
testDeleteUserSuccessfully()                // TC_007
testGetNonExistentUserReturns404()          // TC_013
testLoginWithValidCredentialsSuccessfully() // TC_008
testLoginWithInvalidPasswordFails()         // TC_015
testCreateUserWithoutNameFails()            // TC_011
```

### Variables en Tests

```java
// Usuario test
final String TEST_USER_NAME = "QA Test User";
final String TEST_USER_JOB = "Senior QA Engineer";

// Credenciales válidas
final String VALID_EMAIL = "eve.holt@reqres.in";
final String VALID_PASSWORD = "cityslicka";

// URLs
final String BASE_URL = "https://reqres.in/api";
final String USERS_ENDPOINT = "/users";
final String LOGIN_ENDPOINT = "/login";
```

---

## Fase 5: Arquitectura de Test

### Rest Assured Setup

```
com.qa.ra.client:
  ├── ApiClient.java              # Wrapper Rest Assured - gestiona requests
  ├── UserApiClient.java          # Cliente específico para Users
  └── AuthApiClient.java          # Cliente específico para Auth

com.qa.ra.utils:
  ├── ApiConstants.java           # Constants (URLs, endpoints, credentials)
  ├── RequestHelper.java          # Builders para requests complejos
  └── ResponseValidator.java      # Validaciones reutilizables

com.qa.ra.tests:
  ├── BaseApiTest.java            # Setup/teardown, fixtures
  ├── UserApiTests.java           # Tests de User CRUD
  ├── AuthenticationApiTests.java # Tests de Auth
  └── ResourceApiTests.java       # Tests de Resources (P1)
```

### RestTemplate Mini-lib Setup

```
com.qa.rt.client:
  ├── BaseRestClient.java         # Wrapper RestTemplate
  ├── UserServiceClient.java      # Business-oriented (alto nivel)
  ├── AuthServiceClient.java      # Business-oriented auth
  └── ResourceServiceClient.java  # Business-oriented resources

com.qa.rt.utils:
  ├── ResponseUtils.java          # Parsing y validación de respuestas
  └── ErrorHandler.java           # Manejo de errores

com.qa.rt.tests:
  ├── BaseServiceTest.java        # Setup común
  ├── UserServiceTests.java       # Tests usando UserServiceClient
  └── AuthServiceTests.java       # Tests usando AuthServiceClient
```

---

## Fase 6: Criterios de Aceptación de Implementación

### Para cada Test Case

- ✅ **Compila sin errores**
- ✅ **Ejecuta exitosamente** contra API real (https://reqres.in/api)
- ✅ **Valida todas las aserciones** en la descripción del caso
- ✅ **Maneja timeouts** (> 5 seg considera fallo)
- ✅ **No tiene hard-coded waits** (max 500ms en casos especiales)
- ✅ **Sigue convenciones Java** (camelCase, 80-120 lineas máx)
- ✅ **Incluye comentarios** para lógica compleja
- ✅ **Es independiente** (no requiere orden de ejecución)

### Para Test Suite Completo

- ✅ Todos los P0 (8 casos) implementados y pasando
- ✅ Documentación generada (comentarios Javadoc)
- ✅ README instructions claras
- ✅ Maven build exitoso: `mvn clean test`
- ✅ Reporte HTML (Surefire) disponible

---

## Resumen de Decisiones

| Aspecto | Decisión | Justificación |
|--------|----------|-------------|
| API Seleccionada | ReqRes | Pública, sin auth compleja, CRUD clara |
| Casos P0 | 8 casos | Balance: criticidad vs esfuerzo |
| Tecnología | Rest Assured + RestTemplate | Demostración dual, buenas prácticas |
| Sprint | Current = P0 (8), Next = P1 (6) | Entrega incremental |
| Naming | testAction[Entity]Scenario() | Claridad y trazabilidad |

---

## Documento Vivo

Este mapeo se actualizará cuando:
1. Casos fallidos en ejecución (adjust asserts)
2. Nuevos casos de IA generados
3. Cambios en priorización de negocio
4. Fin de cada sprint (move P1 → P0)
