package com.miloszpodsiadly.loandecision.unit.api.mapper;

import com.miloszpodsiadly.loandecision.api.dto.LoanDecisionRequestDto;
import com.miloszpodsiadly.loandecision.api.mapper.LoanDecisionRequestMapper;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LoanDecisionRequestMapperTest {

    private final LoanDecisionRequestMapper mapper = new LoanDecisionRequestMapper();

    @Test
    void shouldMapRequestDtoToDomainRequest() {
        var result = mapper.toDomain(new LoanDecisionRequestDto("49002010987", 5000, 24));

        assertThat(result.getPersonalCode().getValue()).isEqualTo("49002010987");
        assertThat(result.getRequestedAmount()).isEqualTo(5000);
        assertThat(result.getRequestedPeriodMonths()).isEqualTo(24);
    }
}
