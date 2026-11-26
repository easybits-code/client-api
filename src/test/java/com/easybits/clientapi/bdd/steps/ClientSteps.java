package com.easybits.clientapi.bdd.steps;

import com.easybits.clientapi.dto.ClientRequestDTO;
import com.easybits.clientapi.repository.ClientRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

public class ClientSteps {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private com.easybits.clientapi.repository.AddressRepository addressRepository;

    @Autowired
    private TestContext testContext;

    @Before
    public void cleanDatabase() {
        addressRepository.deleteAll();
        clientRepository.deleteAll();
        testContext.reset();
    }

    @Given("the client database is empty")
    public void theClientDatabaseIsEmpty() {
        assertEquals(0, clientRepository.count());
    }

    @Given("a client is already registered with name {string}, tax ID {string}, phone {string}, email {string}, and hasWhatsapp {boolean}")
    public void aClientIsAlreadyRegistered(String name, String taxId, String phone, String email, Boolean hasWhatsapp) throws Exception {
        ClientRequestDTO request = ClientRequestDTO.builder()
                .name(name)
                .taxId(taxId)
                .phone(phone)
                .email(email)
                .hasWhatsapp(hasWhatsapp)
                .build();

        MvcResult result = mockMvc.perform(post("/api/v1/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andReturn();

        assertEquals(201, result.getResponse().getStatus());
        JsonNode json = objectMapper.readTree(result.getResponse().getContentAsString());
        testContext.setSavedClientId(UUID.fromString(json.get("id").asText()));
    }

    @When("I send a request to register a client with name {string}, tax ID {string}, phone {string}, email {string}, and hasWhatsapp {boolean}")
    public void iSendARequestToRegisterAClient(String name, String taxId, String phone, String email, Boolean hasWhatsapp) throws Exception {
        ClientRequestDTO request = ClientRequestDTO.builder()
                .name(name)
                .taxId(taxId)
                .phone(phone)
                .email(email)
                .hasWhatsapp(hasWhatsapp)
                .build();

        MvcResult result = mockMvc.perform(post("/api/v1/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andReturn();

        testContext.setLastResult(result);

        if (result.getResponse().getStatus() == 201) {
            JsonNode json = objectMapper.readTree(result.getResponse().getContentAsString());
            testContext.setSavedClientId(UUID.fromString(json.get("id").asText()));
        }
    }

    @When("I retrieve the registered client by its UUID")
    public void iRetrieveTheRegisteredClientByItsUuid() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/v1/clients/{id}", testContext.getSavedClientId()))
                .andReturn();
        testContext.setLastResult(result);
    }

    @When("I retrieve a client with a non-existent UUID")
    public void iRetrieveAClientWithANonExistentUuid() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/v1/clients/{id}", UUID.randomUUID()))
                .andReturn();
        testContext.setLastResult(result);
    }

    @When("I retrieve the client by email {string}")
    public void iRetrieveTheClientByEmail(String email) throws Exception {
        MvcResult result = mockMvc.perform(get("/api/v1/clients/email/{email}", email))
                .andReturn();
        testContext.setLastResult(result);
    }

    @When("I retrieve the client by email query param {string}")
    public void iRetrieveTheClientByEmailQueryParam(String email) throws Exception {
        MvcResult result = mockMvc.perform(get("/api/v1/clients").param("email", email))
                .andReturn();
        testContext.setLastResult(result);
    }

    @When("I update the registered client with name {string}, tax ID {string}, phone {string}, email {string}, and hasWhatsapp {boolean}")
    public void iUpdateTheRegisteredClient(String name, String taxId, String phone, String email, Boolean hasWhatsapp) throws Exception {
        ClientRequestDTO request = ClientRequestDTO.builder()
                .name(name)
                .taxId(taxId)
                .phone(phone)
                .email(email)
                .hasWhatsapp(hasWhatsapp)
                .build();

        MvcResult result = mockMvc.perform(put("/api/v1/clients/{id}", testContext.getSavedClientId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andReturn();
        testContext.setLastResult(result);
    }

    @When("I delete the registered client by its UUID")
    public void iDeleteTheRegisteredClientByItsUuid() throws Exception {
        MvcResult result = mockMvc.perform(delete("/api/v1/clients/{id}", testContext.getSavedClientId()))
                .andReturn();
        testContext.setLastResult(result);
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatus) {
        assertEquals(expectedStatus, testContext.getLastResult().getResponse().getStatus());
    }

    @And("the response should contain a valid UUID and normalized tax ID {string}")
    public void theResponseShouldContainAValidUuidAndNormalizedTaxId(String expectedTaxId) throws Exception {
        JsonNode json = objectMapper.readTree(testContext.getLastResult().getResponse().getContentAsString());
        assertNotNull(json.get("id"));
        UUID parsedUuid = UUID.fromString(json.get("id").asText());
        assertNotNull(parsedUuid);
        assertEquals(expectedTaxId, json.get("taxId").asText());
    }

    @And("the response should contain the client name {string} and hasWhatsapp {boolean}")
    public void theResponseShouldContainTheClientNameAndHasWhatsapp(String expectedName, Boolean expectedWhatsapp) throws Exception {
        JsonNode json = objectMapper.readTree(testContext.getLastResult().getResponse().getContentAsString());
        assertEquals(expectedName, json.get("name").asText());
        assertEquals(expectedWhatsapp, json.get("hasWhatsapp").asBoolean());
    }

    @And("the error response should contain message {string}")
    public void theErrorResponseShouldContainMessage(String expectedMessage) throws Exception {
        String content = testContext.getLastResult().getResponse().getContentAsString();
        assertTrue(content.contains(expectedMessage),
                "Expected error response to contain '" + expectedMessage + "', but got: " + content);
    }
}
