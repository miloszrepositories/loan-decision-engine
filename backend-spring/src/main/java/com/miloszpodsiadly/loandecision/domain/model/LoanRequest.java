package com.miloszpodsiadly.loandecision.domain.model;

import java.util.Objects;

public class LoanRequest {

    private final PersonalCode personalCode;
    private final int requestedAmount;
    private final int requestedPeriodMonths;

    public LoanRequest(PersonalCode personalCode, int requestedAmount, int requestedPeriodMonths) {
        this.personalCode = Objects.requireNonNull(personalCode, "personalCode must not be null");
        this.requestedAmount = requestedAmount;
        this.requestedPeriodMonths = requestedPeriodMonths;
    }

    public PersonalCode getPersonalCode() {
        return personalCode;
    }

    public int getRequestedAmount() {
        return requestedAmount;
    }

    public int getRequestedPeriodMonths() {
        return requestedPeriodMonths;
    }
}
