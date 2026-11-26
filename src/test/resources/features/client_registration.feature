Feature: Client Registration and Lifecycle Management
  As an API consumer
  I want to create, query, update, and delete clients with a unique UUID and validated tax ID (CPF)
  So that client records remain consistent and accurate

  Background:
    Given the client database is empty

  Scenario: Successfully register a new client with formatted valid tax ID
    When I send a request to register a client with name "Alice Johnson", tax ID "529.982.247-25", phone "+5511988887777", email "alice.johnson@example.com", and hasWhatsapp true
    Then the response status code should be 201
    And the response should contain a valid UUID and normalized tax ID "52998224725"
    And the response should contain the client name "Alice Johnson" and hasWhatsapp true

  Scenario: Reject registration when tax ID (CPF) check digits are invalid
    When I send a request to register a client with name "Bob Smith", tax ID "123.456.789-00", phone "+5511977776666", email "bob.smith@example.com", and hasWhatsapp false
    Then the response status code should be 400
    And the error response should contain message "Invalid tax ID (CPF)"

  Scenario: Reject registration when tax ID (CPF) has repeated digits
    When I send a request to register a client with name "Charlie Brown", tax ID "111.111.111-11", phone "+5511966665555", email "charlie.brown@example.com", and hasWhatsapp true
    Then the response status code should be 400
    And the error response should contain message "Invalid tax ID (CPF)"

  Scenario: Reject registration with duplicate tax ID
    Given a client is already registered with name "Alice Johnson", tax ID "52998224725", phone "+5511988887777", email "alice@example.com", and hasWhatsapp true
    When I send a request to register a client with name "Another User", tax ID "529.982.247-25", phone "+5511955554444", email "another@example.com", and hasWhatsapp false
    Then the response status code should be 409
    And the error response should contain message "A client with the provided tax ID already exists"

  Scenario: Retrieve an existing client by its UUID
    Given a client is already registered with name "Diana Prince", tax ID "39053344705", phone "+5521999991111", email "diana@example.com", and hasWhatsapp true
    When I retrieve the registered client by its UUID
    Then the response status code should be 200
    And the response should contain the client name "Diana Prince" and hasWhatsapp true

  Scenario: Return 404 when querying a non-existent UUID
    When I retrieve a client with a non-existent UUID
    Then the response status code should be 404
    And the error response should contain message "Client not found with ID:"

  Scenario: Retrieve an existing client by email path
    Given a client is already registered with name "Diana Prince", tax ID "39053344705", phone "+5521999991111", email "diana@example.com", and hasWhatsapp true
    When I retrieve the client by email "diana@example.com"
    Then the response status code should be 200
    And the response should contain the client name "Diana Prince" and hasWhatsapp true

  Scenario: Retrieve an existing client by email query parameter
    Given a client is already registered with name "Diana Prince", tax ID "39053344705", phone "+5521999991111", email "diana@example.com", and hasWhatsapp true
    When I retrieve the client by email query param "diana@example.com"
    Then the response status code should be 200
    And the response should contain the client name "Diana Prince" and hasWhatsapp true

  Scenario: Return 404 when querying a client by non-existent email
    When I retrieve the client by email "nonexistent@example.com"
    Then the response status code should be 404
    And the error response should contain message "Client not found with email:"

  Scenario: Update an existing client successfully
    Given a client is already registered with name "Evan Wright", tax ID "71428793860", phone "+5531988882222", email "evan@example.com", and hasWhatsapp false
    When I update the registered client with name "Evan Wright Jr", tax ID "71428793860", phone "+5531988883333", email "evan.jr@example.com", and hasWhatsapp true
    Then the response status code should be 200
    And the response should contain the client name "Evan Wright Jr" and hasWhatsapp true

  Scenario: Delete an existing client by its UUID
    Given a client is already registered with name "Fiona Gallagher", tax ID "15350946056", phone "+5541977773333", email "fiona@example.com", and hasWhatsapp true
    When I delete the registered client by its UUID
    Then the response status code should be 204
