package com.miloszpodsiadly.loandecision.unit.api.dto;

import com.miloszpodsiadly.loandecision.api.dto.ApiErrorResponseDto;
import com.miloszpodsiadly.loandecision.api.dto.LoanDecisionResponseDto;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ApiDtosTest {

    @Test
    void shouldExposeResponseDtoFields() {
        var dto = new LoanDecisionResponseDto("POSITIVE", 7200, 24, "APPROVED");

        assertThat(dto.decision()).isEqualTo("POSITIVE");
        assertThat(dto.approvedAmount()).isEqualTo(7200);
        assertThat(dto.approvedPeriodMonths()).isEqualTo(24);
        assertThat(dto.reason()).isEqualTo("APPROVED");
    }

    @Test
    void shouldExposeErrorDtoFields() {
        Instant now = Instant.now();
        var dto = new ApiErrorResponseDto(now, 400, "Bad Request", "Validation failed", List.of("loanAmount: invalid"));

        assertThat(dto.timestamp()).isEqualTo(now);
        assertThat(dto.status()).isEqualTo(400);
        assertThat(dto.error()).isEqualTo("Bad Request");
        assertThat(dto.message()).isEqualTo("Validation failed");
        assertThat(dto.details()).containsExactly("loanAmount: invalid");
    }
}
