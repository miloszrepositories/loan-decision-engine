package com.miloszpodsiadly.loandecision.api.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.NotNull;

public record LoanDecisionRequestDto(
        @NotBlank(message = "personalCode is required")
        @Pattern(regexp = "\\d{11}", message = "personalCode must contain exactly 11 digits")
        String personalCode,
        @NotNull(message = "loanAmount is required")
        @Min(value = 2000, message = "loanAmount must be between 2000 and 10000")
        @Max(value = 10000, message = "loanAmount must be between 2000 and 10000")
        Integer loanAmount,
        @NotNull(message = "loanPeriodMonths is required")
        @Min(value = 12, message = "loanPeriodMonths must be between 12 and 60")
        @Max(value = 60, message = "loanPeriodMonths must be between 12 and 60")
        Integer loanPeriodMonths
) {
}
