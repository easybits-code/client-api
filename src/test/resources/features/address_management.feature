Feature: Address Management
  As an API consumer
  I want to create, query, update, and delete addresses associated with a client
  So that a client can have multiple addresses and maintain up-to-date location records

  Background:
    Given the client database is empty

  Scenario: Successfully register an address for an existing client
    Given a client is already registered with name "Carlos Silva", tax ID "52998224725", phone "+5511988887777", email "carlos.silva@example.com", and hasWhatsapp true
    When I create an address with address "Av. Paulista, 1000", cep "01310100", city "Sao Paulo", state "SP" for the registered client
    Then the response status code should be 201
    And the address response should contain address "Av. Paulista, 1000", cep "01310100", city "Sao Paulo", state "SP"

  Scenario: Register multiple addresses for a single client (1:N relationship)
    Given a client is already registered with name "Mariana Souza", tax ID "39053344705", phone "+5521999991111", email "mariana.souza@example.com", and hasWhatsapp false
    When I create an address with address "Rua das Flores, 123", cep "20000000", city "Rio de Janeiro", state "RJ" for the registered client
    Then the response status code should be 201
    When I create an address with address "Av. Atlantica, 456", cep "22070000", city "Rio de Janeiro", state "RJ" for the registered client
    Then the response status code should be 201
    When I list all addresses for the registered client
    Then the response status code should be 200
    And the address list should contain 2 addresses

  Scenario: Reject address registration when CEP has more than 8 digits
    Given a client is already registered with name "Juliana Prado", tax ID "71428793860", phone "+5531988882222", email "juliana@example.com", and hasWhatsapp true
    When I create an address with address "Rua ABC, 50", cep "123456789", city "Belo Horizonte", state "MG" for the registered client
    Then the response status code should be 400
    And the error response should contain message "CEP must be a numeric string with at most 8 digits"

  Scenario: Reject address registration when CEP contains letters
    Given a client is already registered with name "Lucas Lima", tax ID "15350946056", phone "+5541977773333", email "lucas@example.com", and hasWhatsapp false
    When I create an address with address "Rua DEF, 60", cep "01310A00", city "Curitiba", state "PR" for the registered client
    Then the response status code should be 400
    And the error response should contain message "CEP must be a numeric string with at most 8 digits"

  Scenario: Reject address registration when client does not exist
    When I create an address for a non-existent client with address "Rua Fantasma, 999", cep "01001000", city "Sao Paulo", state "SP"
    Then the response status code should be 404
    And the error response should contain message "Client not found with ID:"

  Scenario: Retrieve address by UUID
    Given a client is already registered with name "Diana Prince", tax ID "39053344705", phone "+5521999991111", email "diana@example.com", and hasWhatsapp true
    And an address with address "SQS 305 Bloco A", cep "70344010", city "Brasilia", state "DF" is created for the client
    When I retrieve the registered address by its UUID
    Then the response status code should be 200
    And the address response should contain address "SQS 305 Bloco A", cep "70344010", city "Brasilia", state "DF"

  Scenario: Update an existing address
    Given a client is already registered with name "Evan Wright", tax ID "71428793860", phone "+5531988882222", email "evan@example.com", and hasWhatsapp false
    And an address with address "Av. Oceanica, 500", cep "40140130", city "Salvador", state "BA" is created for the client
    When I update the registered address with address "Av. Sete de Setembro, 800", cep "40060001", city "Salvador", state "BA"
    Then the response status code should be 200
    And the address response should contain address "Av. Sete de Setembro, 800", cep "40060001", city "Salvador", state "BA"

  Scenario: Delete an address by UUID
    Given a client is already registered with name "Fiona Gallagher", tax ID "15350946056", phone "+5541977773333", email "fiona@example.com", and hasWhatsapp true
    And an address with address "Av. Beira Mar, 100", cep "60165121", city "Fortaleza", state "CE" is created for the client
    When I delete the registered address by its UUID
    Then the response status code should be 204

  Scenario: Retrieve client details with addresses by UUID
    Given a client is already registered with name "Alice Johnson", tax ID "52998224725", phone "+5511988887777", email "alice.johnson@example.com", and hasWhatsapp true
    And an address with address "Av. Paulista, 1000", cep "01310100", city "Sao Paulo", state "SP" is created for the client
    And an address with address "Rua Augusta, 500", cep "01305000", city "Sao Paulo", state "SP" is created for the client
    When I retrieve client details by UUID
    Then the response status code should be 200
    And the response should contain the client name "Alice Johnson" and hasWhatsapp true
    And the client response should contain 2 addresses

  Scenario: Retrieve client details with addresses by email
    Given a client is already registered with name "Alice Johnson", tax ID "52998224725", phone "+5511988887777", email "alice.johnson@example.com", and hasWhatsapp true
    And an address with address "Av. Paulista, 1000", cep "01310100", city "Sao Paulo", state "SP" is created for the client
    When I retrieve client details by email "alice.johnson@example.com"
    Then the response status code should be 200
    And the response should contain the client name "Alice Johnson" and hasWhatsapp true
    And the client response should contain 1 addresses

  Scenario: Return 404 when querying client details by non-existent UUID
    When I retrieve client details by a non-existent UUID
    Then the response status code should be 404
    And the error response should contain message "Client not found with ID:"

  Scenario: Return 404 when querying client details by non-existent email
    When I retrieve client details by non-existent email "ghost@example.com"
    Then the response status code should be 404
    And the error response should contain message "Client not found with email:"
