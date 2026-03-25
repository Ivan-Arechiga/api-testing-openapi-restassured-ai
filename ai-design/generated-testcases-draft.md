# Generated Test Cases (Raw Output from AI)

## Información de Generación
- **Fecha Generación:** 2024-03-25  
- **Modelo IA:** Claude/ChatGPT (simulado)
- **Prompts utilizados:** prompt-openapi-to-testcases.md  
- **Fuente:** Especificación OpenAPI en spec/reqres-openapi.yaml  

---

## CASOS POSITIVOS (Happy Path)

### TC_001: List Users - First Page
```json
{
  "id": "TC_001",
  "summary": "Retrieve first page of users successfully",
  "operation": "GET /users",
  "method": "GET",
  "request": {
    "path": "/users",
    "query_params": {
      "page": 1
    }
  },
  "expected_status_code": 200,
  "expected_response": {
    "body": {
      "page": 1,
      "per_page": 6,
      "total": 12,
      "total_pages": 2,
      "data": [
        {
          "id": 1,
          "email": "george.bluth@reqres.in",
          "first_name": "George",
          "last_name": "Bluth",
          "avatar": "https://reqres.in/img/faces/1-image.jpg"
        }
      ]
    }
  },
  "validations": [
    "Status code == 200",
    "Response has 'page', 'per_page', 'total', 'total_pages' fields",
    "data array is not empty",
    "Each user has id, email, first_name, last_name, avatar"
  ],
  "priority": "P0",
  "type": "Positive",
  "impact": "Critical"
}
```

### TC_002: List Users - Second Page
```json
{
  "id": "TC_002",
  "summary": "Retrieve second page of users",
  "operation": "GET /users?page=2",
  "method": "GET",
  "request": {
    "path": "/users",
    "query_params": {
      "page": 2
    }
  },
  "expected_status_code": 200,
  "expected_response": {
    "body": {
      "page": 2,
      "per_page": 6,
      "total": 12,
      "total_pages": 2
    }
  },
  "validations": [
    "Status code == 200",
    "page field == 2",
    "data array contains different users than page 1",
    "total_pages is still 2"
  ],
  "priority": "P0",
  "type": "Positive",
  "impact": "High"
}
```

### TC_003: Create User Successfully
```json
{
  "id": "TC_003",
  "summary": "Create a new user with valid data",
  "operation": "POST /users",
  "method": "POST",
  "request": {
    "path": "/users",
    "headers": {
      "Content-Type": "application/json"
    },
    "body": {
      "name": "John Doe",
      "job": "Senior QA Engineer"
    }
  },
  "expected_status_code": 201,
  "expected_response": {
    "body": {
      "name": "John Doe",
      "job": "Senior QA Engineer",
      "id": "{{generated_id}}",
      "createdAt": "{{current_timestamp_iso8601}}"
    }
  },
  "validations": [
    "Status code == 201",
    "Response has 'id' field (not empty)",
    "Response has 'createdAt' field in ISO 8601 format",
    "name and job match request payload",
    "id is string or number"
  ],
  "priority": "P0",
  "type": "Positive",
  "impact": "Critical"
}
```

### TC_004: Get Single User by ID
```json
{
  "id": "TC_004",
  "summary": "Retrieve a specific user by ID",
  "operation": "GET /users/{id}",
  "method": "GET",
  "request": {
    "path": "/users/1",
    "variables": {
      "id": 1
    }
  },
  "expected_status_code": 200,
  "expected_response": {
    "body": {
      "data": {
        "id": 1,
        "email": "george.bluth@reqres.in",
        "first_name": "George",
        "last_name": "Bluth",
        "avatar": "https://reqres.in/img/faces/1-image.jpg"
      }
    }
  },
  "validations": [
    "Status code == 200",
    "Response has 'data' wrapper object",
    "data.id == 1",
    "data contains email, first_name, last_name, avatar"
  ],
  "priority": "P0",
  "type": "Positive",
  "impact": "Critical"
}
```

### TC_005: Update User (Full - PUT)
```json
{
  "id": "TC_005",
  "summary": "Update user completely with PUT",
  "operation": "PUT /users/{id}",
  "method": "PUT",
  "request": {
    "path": "/users/2",
    "headers": {
      "Content-Type": "application/json"
    },
    "body": {
      "name": "Janet Updated",
      "job": "QA Lead Updated"
    }
  },
  "expected_status_code": 200,
  "expected_response": {
    "body": {
      "name": "Janet Updated",
      "job": "QA Lead Updated",
      "updatedAt": "{{current_timestamp_iso8601}}"
    }
  },
  "validations": [
    "Status code == 200",
    "Response contains updatedAt field",
    "name and job updated as sent"
  ],
  "priority": "P1",
  "type": "Positive",
  "impact": "High"
}
```

### TC_006: Partial Update User (PATCH)
```json
{
  "id": "TC_006",
  "summary": "Partially update user with PATCH (only name)",
  "operation": "PATCH /users/{id}",
  "method": "PATCH",
  "request": {
    "path": "/users/2",
    "headers": {
      "Content-Type": "application/json"
    },
    "body": {
      "name": "Janet Partial"
    }
  },
  "expected_status_code": 200,
  "expected_response": {
    "body": {
      "name": "Janet Partial",
      "updatedAt": "{{current_timestamp_iso8601}}"
    }
  },
  "validations": [
    "Status code == 200",
    "name field is updated",
    "job field may or may not be in response (PATCH behavior)"
  ],
  "priority": "P1",
  "type": "Positive",
  "impact": "High"
}
```

### TC_007: Delete User
```json
{
  "id": "TC_007",
  "summary": "Delete a user successfully",
  "operation": "DELETE /users/{id}",
  "method": "DELETE",
  "request": {
    "path": "/users/2"
  },
  "expected_status_code": 204,
  "expected_response": {
    "body": ""
  },
  "validations": [
    "Status code == 204",
    "Response body is empty or null",
    "Subsequent GET /users/2 returns 404"
  ],
  "priority": "P0",
  "type": "Positive",
  "impact": "Critical"
}
```

### TC_008: Login Successfully
```json
{
  "id": "TC_008",
  "summary": "Login with valid credentials",
  "operation": "POST /login",
  "method": "POST",
  "request": {
    "path": "/login",
    "headers": {
      "Content-Type": "application/json"
    },
    "body": {
      "email": "eve.holt@reqres.in",
      "password": "cityslicka"
    }
  },
  "expected_status_code": 200,
  "expected_response": {
    "body": {
      "token": "QpwL5tke4Pnpja7X4"
    }
  },
  "validations": [
    "Status code == 200",
    "token field is present and not empty",
    "token is string"
  ],
  "priority": "P0",
  "type": "Positive",
  "impact": "Critical"
}
```

### TC_009: Get Resources List
```json
{
  "id": "TC_009",
  "summary": "Retrieve resources list",
  "operation": "GET /resources",
  "method": "GET",
  "request": {
    "path": "/resources"
  },
  "expected_status_code": 200,
  "expected_response": {
    "body": {
      "page": 1,
      "per_page": 6,
      "total": 12,
      "total_pages": 2,
      "data": [
        {
          "id": 1,
          "name": "cerulean",
          "year": 2000,
          "color": "#98D8C8",
          "pantone_value": "15-1546"
        }
      ]
    }
  },
  "validations": [
    "Status code == 200",
    "Response has pagination fields",
    "data array contains resources with id, name, year, color, pantone_value"
  ],
  "priority": "P1",
  "type": "Positive",
  "impact": "High"
}
```

### TC_010: Get Single Resource by ID
```json
{
  "id": "TC_010",
  "summary": "Retrieve a specific resource",
  "operation": "GET /resources/{id}",
  "method": "GET",
  "request": {
    "path": "/resources/1"
  },
  "expected_status_code": 200,
  "expected_response": {
    "body": {
      "data": {
        "id": 1,
        "name": "cerulean",
        "year": 2000,
        "color": "#98D8C8",
        "pantone_value": "15-1546"
      }
    }
  },
  "validations": [
    "Status code == 200",
    "Response wrapped in 'data' object",
    "All resource properties present"
  ],
  "priority": "P1",
  "type": "Positive",
  "impact": "High"
}
```

---

## CASOS NEGATIVOS (Validación y Errores)

### TC_011: Create User - Missing Name Field
```json
{
  "id": "TC_011",
  "summary": "Create user without required 'name' field",
  "operation": "POST /users",
  "method": "POST",
  "request": {
    "body": {
      "job": "QA Engineer"
    }
  },
  "expected_status_code": 400,
  "expected_response": {
    "body": {
      "error": "{{error_message}}"
    }
  },
  "validations": [
    "Status code == 400",
    "Response includes error message or details about missing 'name'"
  ],
  "priority": "P0",
  "type": "Negative",
  "impact": "Critical"
}
```

### TC_012: Create User - Missing Job Field
```json
{
  "id": "TC_012",
  "summary": "Create user without required 'job' field",
  "operation": "POST /users",
  "method": "POST",
  "request": {
    "body": {
      "name": "Jane Doe"
    }
  },
  "expected_status_code": 400,
  "expected_status_alt": 201,
  "note": "ReqRes may accept this. Check actual behavior.",
  "priority": "P1",
  "type": "Negative",
  "impact": "High"
}
```

### TC_013: Get User - NonExistent ID
```json
{
  "id": "TC_013",
  "summary": "Get user with ID that doesn't exist",
  "operation": "GET /users/{id}",
  "method": "GET",
  "request": {
    "path": "/users/9999"
  },
  "expected_status_code": 404,
  "expected_response": {
    "body": {}
  },
  "validations": [
    "Status code == 404",
    "Response body empty or contains error"
  ],
  "priority": "P0",
  "type": "Negative",
  "impact": "Critical"
}
```

### TC_014: Login - Invalid Email
```json
{
  "id": "TC_014",
  "summary": "Login with invalid email format",
  "operation": "POST /login",
  "method": "POST",
  "request": {
    "body": {
      "email": "not-an-email",
      "password": "anypassword"
    }
  },
  "expected_status_code": 400,
  "priority": "P1",
  "type": "Negative",
  "impact": "High"
}
```

### TC_015: Login - Wrong Credentials
```json
{
  "id": "TC_015",
  "summary": "Login with correct email but wrong password",
  "operation": "POST /login",
  "method": "POST",
  "request": {
    "body": {
      "email": "eve.holt@reqres.in",
      "password": "wrongpassword"
    }
  },
  "expected_status_code": 400,
  "expected_response": {
    "body": {
      "error": "user not found"
    }
  },
  "validations": [
    "Status code == 400",
    "No token returned",
    "Error message present"
  ],
  "priority": "P0",
  "type": "Negative",
  "impact": "Critical"
}
```

### TC_016: Login - Missing Password
```json
{
  "id": "TC_016",
  "summary": "Login without password",
  "operation": "POST /login",
  "method": "POST",
  "request": {
    "body": {
      "email": "eve.holt@reqres.in"
    }
  },
  "expected_status_code": 400,
  "priority": "P1",
  "type": "Negative",
  "impact": "High"
}
```

### TC_017: Delete User - NonExistent ID
```json
{
  "id": "TC_017",
  "summary": "Delete user with non-existent ID",
  "operation": "DELETE /users/{id}",
  "method": "DELETE",
  "request": {
    "path": "/users/9999"
  },
  "expected_status_code": 404,
  "priority": "P1",
  "type": "Negative",
  "impact": "Medium"
}
```

---

## EDGE CASES

### TC_018: Create User - Very Long Name (100+ chars)
```json
{
  "id": "TC_018",
  "summary": "Create user with excessively long name",
  "operation": "POST /users",
  "method": "POST",
  "request": {
    "body": {
      "name": "This is a very very very long name that exceeds reasonable limits and is testing the boundary conditions of the API field validation with more than 100 characters",
      "job": "QA"
    }
  },
  "expected_status_code_options": [201, 400],
  "note": "Depends on API validation rules (maxLength enforcement)",
  "priority": "P2",
  "type": "Edge",
  "impact": "Low"
}
```

### TC_019: List Users - Page Out of Range
```json
{
  "id": "TC_019",
  "summary": "Request page number that doesn't exist",
  "operation": "GET /users?page=9999",
  "method": "GET",
  "request": {
    "path": "/users",
    "query_params": {
      "page": 9999
    }
  },
  "expected_status_code": 200,
  "expected_response": {
    "body": {
      "page": 9999,
      "data": []
    }
  },
  "note": "RESTful APIs typically return 200 with empty data rather than 404 for pagination",
  "priority": "P2",
  "type": "Edge",
  "impact": "Low"
}
```

### TC_020: Create User - Empty Strings
```json
{
  "id": "TC_020",
  "summary": "Create user with empty name and job",
  "operation": "POST /users",
  "method": "POST",
  "request": {
    "body": {
      "name": "",
      "job": ""
    }
  },
  "expected_status_code_options": [201, 400],
  "note": "Check if empty strings are considered valid",
  "priority": "P2",
  "type": "Edge",
  "impact": "Low"
}
```

### TC_021: Create User - Special Characters
```json
{
  "id": "TC_021",
  "summary": "Create user with special characters and emojis",
  "operation": "POST /users",
  "method": "POST",
  "request": {
    "body": {
      "name": "José García 🚀 <script>",
      "job": "QA & Automation | Dev#2"
    }
  },
  "expected_status_code": 201,
  "note": "Validate Unicode and special character handling",
  "priority": "P2",
  "type": "Edge",
  "impact": "Low"
}
```

---

## Test Cases Summary

| Count | Type | Priority | Notes |
|-------|------|----------|-------|
| 10 | Positive | P0: 5, P1: 5 | Core functionality |
| 7 | Negative | P0: 3, P1: 4 | Validation & errors |
| 4 | Edge | P2: 4 | Boundary conditions |
| **21** | **Total** | - | Ready for prioritization |

---

## Notas sobre la Salida

1. **IDs de Casos**: TC_001 a TC_021 (nomenclatura clara)
2. **Formato**: JSON para parsing automático en herramientas
3. **Prioridad**: P0 (Crítico), P1 (Alto), P2 (Bajo) - alineada con business-requirements.md
4. **Impacto**: Critical, High, Medium, Low - para risk assessment
5. **Validaciones**: Explícitas y verificables
6. **Notas**: Comportamientos inciertos marcados para verificación manual

---

## Próximos Pasos en mapping-ai-to-implementation.md

Con estos casos generados, el QA Lead debe:
1. **Filtrar redundancias** (ej: TC_002 es muy similar a TC_001)
2. **Priorizar** según criticidad × impacto
3. **Seleccionar P0 y P1** para implementación inicial
4. **Mapear a clases de test** (ej: UserApiTests.java, ResourceApiTests.java)
5. **Eliminar edge cases complejos** si no son viables en sprint actual
