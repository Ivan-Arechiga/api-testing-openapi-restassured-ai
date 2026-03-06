# API Testing - OpenAPI + IA + Rest Assured + RestTemplate

Flujo completo: **Swagger/OpenAPI + IA → Casos de prueba → Implementación**.

## 🚀 Quick Start

```bash
# Rest Assured tests
mvn clean test -Dtest=RestAssuredTests

# RestTemplate framework tests  
mvn clean test -Dtest=RestTemplateTests
📁 Estructura
text
spec/                 # OpenAPI/Swagger
requirements/         # Reglas de negocio
ai-design/            # Prompts y casos generados por IA
rest-assured/         # Tests clásicos
resttemplate-lib/     # Tu framework personalizado
🎯 Flujo demostrativo
text
1. OpenAPI spec → IA → Casos de prueba generados
2. Priorización manual → Implementación
3. Rest Assured + RestTemplate Framework
📖 Próximamente
 Casos generados desde Petstore API

 Prompts y ejemplos de IA

 Validación de contratos OpenAPI
