# Client API - Java 17 & Spring Boot

REST API for client management built with **Java 17**, **Spring Boot 3**, **Lombok**, **H2 In-Memory Database**, **OpenAPI / Swagger**, **Modern Structured Logging (MDC + JSON)**, and **BDD Tests with Cucumber**.

## Features & Endpoints

- `POST /api/v1/clients` - Register a new client
- `GET /api/v1/clients` - List all registered clients
- `GET /api/v1/clients/{id}` - Retrieve a client by unique UUID
- `PUT /api/v1/clients/{id}` - Update an existing client
- `DELETE /api/v1/clients/{id}` - Delete a client

## Domain Fields

- `id`: Auto-generated unique `UUID`
- `name`: Client full name
- `taxId`: Brazilian individual taxpayer ID (CPF - 11 digits with check-digit validation)
- `phone`: Contact phone number
- `email`: Unique e-mail address
- `hasWhatsapp`: Boolean flag indicating whether the phone has WhatsApp

## Running the Application

```bash
mvn spring-boot:run
```

## Documentation & Database Console

- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8080/v3/api-docs`
- **H2 Console**: `http://localhost:8080/h2-console`
  - **JDBC URL**: `jdbc:h2:mem:clientdb`
  - **User**: `sa`
  - **Password**: *(empty)*

## Running BDD Tests (Cucumber)

```bash
mvn test
```
