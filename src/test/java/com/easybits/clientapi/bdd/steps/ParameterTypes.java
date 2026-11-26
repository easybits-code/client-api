package com.easybits.clientapi.bdd.steps;

import io.cucumber.java.ParameterType;

public class ParameterTypes {
    @ParameterType(name = "boolean", value = "true|false")
    public Boolean booleanType(String value) {
        return Boolean.valueOf(value);
    }
}
