package com.easybits.clientapi.bdd.steps;

import com.easybits.clientapi.dto.AddressRequestDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

public class AddressSteps {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private TestContext testContext;

    @When("I create an address with address {string}, cep {string}, city {string}, state {string} for the registered client")
    public void iCreateAnAddressForTheRegisteredClient(String address, String cep, String city, String state) throws Exception {
        AddressRequestDTO request = AddressRequestDTO.builder()
                .clientId(testContext.getSavedClientId())
                .address(address)
                .cep(cep)
                .city(city)
                .state(state)
                .build();

        MvcResult result = mockMvc.perform(post("/api/v1/addresses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andReturn();

        testContext.setLastResult(result);

        if (result.getResponse().getStatus() == 201) {
            JsonNode json = objectMapper.readTree(result.getResponse().getContentAsString());
            testContext.setSavedAddressId(UUID.fromString(json.get("id").asText()));
        }
    }

    @When("I create an address for a non-existent client with address {string}, cep {string}, city {string}, state {string}")
    public void iCreateAnAddressForNonExistentClient(String address, String cep, String city, String state) throws Exception {
        AddressRequestDTO request = AddressRequestDTO.builder()
                .clientId(UUID.randomUUID())
                .address(address)
                .cep(cep)
                .city(city)
                .state(state)
                .build();

        MvcResult result = mockMvc.perform(post("/api/v1/addresses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andReturn();

        testContext.setLastResult(result);
    }

    @And("an address with address {string}, cep {string}, city {string}, state {string} is created for the client")
    public void anAddressIsCreatedForTheClient(String address, String cep, String city, String state) throws Exception {
        AddressRequestDTO request = AddressRequestDTO.builder()
                .clientId(testContext.getSavedClientId())
                .address(address)
                .cep(cep)
                .city(city)
                .state(state)
                .build();

        MvcResult result = mockMvc.perform(post("/api/v1/addresses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andReturn();

        assertEquals(201, result.getResponse().getStatus());
        JsonNode json = objectMapper.readTree(result.getResponse().getContentAsString());
        testContext.setSavedAddressId(UUID.fromString(json.get("id").asText()));
    }

    @When("I list all addresses for the registered client")
    public void iListAllAddressesForTheRegisteredClient() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/v1/clients/{clientId}/addresses", testContext.getSavedClientId()))
                .andReturn();
        testContext.setLastResult(result);
    }

    @When("I retrieve the registered address by its UUID")
    public void iRetrieveTheRegisteredAddressByItsUuid() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/v1/addresses/{id}", testContext.getSavedAddressId()))
                .andReturn();
        testContext.setLastResult(result);
    }

    @When("I update the registered address with address {string}, cep {string}, city {string}, state {string}")
    public void iUpdateTheRegisteredAddress(String address, String cep, String city, String state) throws Exception {
        AddressRequestDTO request = AddressRequestDTO.builder()
                .clientId(testContext.getSavedClientId())
                .address(address)
                .cep(cep)
                .city(city)
                .state(state)
                .build();

        MvcResult result = mockMvc.perform(put("/api/v1/addresses/{id}", testContext.getSavedAddressId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andReturn();
        testContext.setLastResult(result);
    }

    @When("I delete the registered address by its UUID")
    public void iDeleteTheRegisteredAddressByItsUuid() throws Exception {
        MvcResult result = mockMvc.perform(delete("/api/v1/addresses/{id}", testContext.getSavedAddressId()))
                .andReturn();
        testContext.setLastResult(result);
    }

    @And("the address response should contain address {string}, cep {string}, city {string}, state {string}")
    public void theAddressResponseShouldContain(String expectedAddress, String expectedCep, String expectedCity, String expectedState) throws Exception {
        JsonNode json = objectMapper.readTree(testContext.getLastResult().getResponse().getContentAsString());
        assertNotNull(json.get("id"));
        assertEquals(expectedAddress, json.get("address").asText());
        assertEquals(expectedCep, json.get("cep").asText());
        assertEquals(expectedCity, json.get("city").asText());
        assertEquals(expectedState, json.get("state").asText());
        assertEquals(testContext.getSavedClientId().toString(), json.get("clientId").asText());
    }

    @And("the address list should contain {int} addresses")
    public void theAddressListShouldContainAddresses(int expectedCount) throws Exception {
        JsonNode json = objectMapper.readTree(testContext.getLastResult().getResponse().getContentAsString());
        assertEquals(expectedCount, json.size());
    }

    @When("I retrieve the complete client by UUID")
    @When("I retrieve client details by UUID")
    public void iRetrieveTheCompleteClientByUuid() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/v1/clients/{id}/details", testContext.getSavedClientId()))
                .andReturn();
        testContext.setLastResult(result);
    }

    @When("I retrieve the complete client by a non-existent UUID")
    @When("I retrieve client details by a non-existent UUID")
    public void iRetrieveTheCompleteClientByNonExistentUuid() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/v1/clients/{id}/details", UUID.randomUUID()))
                .andReturn();
        testContext.setLastResult(result);
    }

    @When("I retrieve the complete client by email {string}")
    @When("I retrieve client details by email {string}")
    public void iRetrieveTheCompleteClientByEmail(String email) throws Exception {
        MvcResult result = mockMvc.perform(get("/api/v1/clients/email/{email}/details", email))
                .andReturn();
        testContext.setLastResult(result);
    }

    @When("I retrieve the complete client by non-existent email {string}")
    @When("I retrieve client details by non-existent email {string}")
    public void iRetrieveTheCompleteClientByNonExistentEmail(String email) throws Exception {
        MvcResult result = mockMvc.perform(get("/api/v1/clients/email/{email}/details", email))
                .andReturn();
        testContext.setLastResult(result);
    }

    @And("the client response should contain {int} addresses")
    public void theClientResponseShouldContainAddresses(int expectedCount) throws Exception {
        JsonNode json = objectMapper.readTree(testContext.getLastResult().getResponse().getContentAsString());
        assertNotNull(json.get("addresses"), "Expected addresses field in response");
        assertEquals(expectedCount, json.get("addresses").size());
    }
}
