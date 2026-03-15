package com.miloszpodsiadly.loandecision.domain.model;

public class LoanOffer {

    private final int approvedAmount;
    private final int approvedPeriodMonths;

    public LoanOffer(int approvedAmount, int approvedPeriodMonths) {
        this.approvedAmount = approvedAmount;
        this.approvedPeriodMonths = approvedPeriodMonths;
    }

    public int getApprovedAmount() {
        return approvedAmount;
    }

    public int getApprovedPeriodMonths() {
        return approvedPeriodMonths;
    }
}
