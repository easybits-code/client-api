package com.easybits.clientapi.bdd.steps;

import org.springframework.stereotype.Component;
import org.springframework.test.web.servlet.MvcResult;

import java.util.UUID;

@Component
public class TestContext {

    private MvcResult lastResult;
    private UUID savedClientId;
    private UUID savedAddressId;

    public void reset() {
        this.lastResult = null;
        this.savedClientId = null;
        this.savedAddressId = null;
    }

    public MvcResult getLastResult() {
        return lastResult;
    }

    public void setLastResult(MvcResult lastResult) {
        this.lastResult = lastResult;
    }

    public UUID getSavedClientId() {
        return savedClientId;
    }

    public void setSavedClientId(UUID savedClientId) {
        this.savedClientId = savedClientId;
    }

    public UUID getSavedAddressId() {
        return savedAddressId;
    }

    public void setSavedAddressId(UUID savedAddressId) {
        this.savedAddressId = savedAddressId;
    }
}
