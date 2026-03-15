package com.miloszpodsiadly.loandecision.domain.model;

import java.util.Objects;

public class CustomerProfile {

    private final PersonalCode personalCode;
    private final CustomerStatus status;
    private final Integer creditModifier;

    public CustomerProfile(PersonalCode personalCode, CustomerStatus status, Integer creditModifier) {
        this.personalCode = Objects.requireNonNull(personalCode, "personalCode must not be null");
        this.status = Objects.requireNonNull(status, "status must not be null");
        this.creditModifier = creditModifier;
    }

    public PersonalCode getPersonalCode() {
        return personalCode;
    }

    public CustomerStatus getStatus() {
        return status;
    }

    public Integer getCreditModifier() {
        return creditModifier;
    }

    public boolean hasDebt() {
        return status == CustomerStatus.DEBT;
    }
}
