# Expense Backend (Spring Boot)

Backend API em Java 21 + Spring Boot para controle de gastos, com autenticacao Google e emissao de JWT.

## Stack
- Java 21
- Spring Boot 3.5.x
- Maven
- Spring Web, Security, Validation, Data JPA
- PostgreSQL + Flyway
- JWT (JJWT)
- OpenAPI/Swagger (springdoc)
- Observabilidade: Actuator + Prometheus + logs com correlation id

## Docker
```bash
docker compose up --build -d
```

## Endpoints uteis
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`
- Health: `http://localhost:8080/actuator/health`
- App metrics: `http://localhost:8080/actuator/prometheus`
- Prometheus UI: `http://localhost:9090`

## Prometheus (consulta rapida)
No Expression Browser do Prometheus (`http://localhost:9090`), exemplo:
- `http_server_requests_seconds_count{application="expense-backend"}`

## Configuracao por env
- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`
- `APP_GOOGLE_CLIENT_ID`
- `APP_SECURITY_JWT_SECRET`
- `APP_SECURITY_JWT_EXPIRATION_SECONDS`

## Testes
```bash
./mvnw test
```

Foram adicionados testes unitarios para service, JWT e correlation filter.
