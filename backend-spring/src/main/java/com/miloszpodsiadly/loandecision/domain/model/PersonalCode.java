package com.miloszpodsiadly.loandecision.domain.model;

import java.util.Objects;

public class PersonalCode {

    private final String value;

    public PersonalCode(String value) {
        this.value = Objects.requireNonNull(value, "personalCode must not be null");
    }

    public String getValue() {
        return value;
    }
}
