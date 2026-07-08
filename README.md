# UMS SIPS API

Production-ready Java 21 Spring Boot 4.0.6 boilerplate for the UMS SIPS API.

## Highlights
- Spring Web MVC, Validation, Data JPA, Security, Actuator, Cache
- OpenAPI with springdoc-openapi
- JWT-based auth filter with remote introspection support
- Caffeine cache
- MapStruct + Lombok
- UUID-based JPA entities
- Product sample domain with layered architecture

## Run
```powershell
./gradlew.bat clean test
./gradlew.bat bootRun
```

## Endpoints
- `GET /api/management/health`
- `GET /api/swagger-ui.html`
- `POST /api/sips/v1/products`
