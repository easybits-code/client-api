# Client API - Java 17 & Spring Boot

REST API for client management built with **Java 17**, **Spring Boot 3**, **Lombok**, **H2 In-Memory Database**, **OpenAPI / Swagger**, **Modern Structured Logging (MDC + JSON)**, and **BDD Tests with Cucumber**.

## Features & Endpoints

- `POST /api/v1/clients` - Register a new client
- `GET /api/v1/clients` - List all registered clients
- `GET /api/v1/clients/{id}` - Retrieve a client by unique UUID
- `GET /api/v1/clients/{id}/details` - Retrieve client details including all addresses by UUID
- `GET /api/v1/clients/email/{email}` (or `GET /api/v1/clients?email={email}`) - Retrieve a client by unique email address
- `GET /api/v1/clients/email/{email}/details` - Retrieve client details including all addresses by email address
- `PUT /api/v1/clients/{id}` - Update an existing client
- `DELETE /api/v1/clients/{id}` - Delete a client
- `POST /api/v1/addresses` - Register a new address (with `clientId` in payload)
- `POST /api/v1/clients/{clientId}/addresses` - Register a new address for a client
- `GET /api/v1/addresses` - List all addresses (optional `clientId` filter parameter)
- `GET /api/v1/clients/{clientId}/addresses` - List all addresses for a specific client
- `GET /api/v1/addresses/{id}` - Retrieve an address by unique UUID
- `PUT /api/v1/addresses/{id}` - Update an existing address
- `DELETE /api/v1/addresses/{id}` - Delete an address

## Domain Fields

### Client
- `id`: Auto-generated unique `UUID`
- `name`: Client full name
- `taxId`: Brazilian individual taxpayer ID (CPF - 11 digits with check-digit validation)
- `phone`: Contact phone number
- `email`: Unique e-mail address
- `hasWhatsapp`: Boolean flag indicating whether the phone has WhatsApp
- `addresses`: One-to-Many collection of associated `Address` entities

### Address
- `id`: Auto-generated unique `UUID`
- `clientId`: Client unique `UUID` (Many-to-One relationship)
- `address`: Street address and number (string)
- `cep`: Brazilian postal code (numeric string with max 8 digits)
- `city`: City name (string)
- `state`: State abbreviation or name (string)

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
