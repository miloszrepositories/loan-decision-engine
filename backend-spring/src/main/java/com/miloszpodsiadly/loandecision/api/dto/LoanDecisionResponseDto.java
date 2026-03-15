package com.miloszpodsiadly.loandecision.api.dto;

public record LoanDecisionResponseDto(
        String decision,
        Integer approvedAmount,
        Integer approvedPeriodMonths,
        String reason
) {
}
