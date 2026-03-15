package com.miloszpodsiadly.loandecision.unit.api.mapper;

import com.miloszpodsiadly.loandecision.api.mapper.LoanDecisionResponseMapper;
import com.miloszpodsiadly.loandecision.domain.model.DecisionReason;
import com.miloszpodsiadly.loandecision.domain.model.LoanDecisionResult;
import com.miloszpodsiadly.loandecision.domain.model.LoanOffer;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LoanDecisionResponseMapperTest {

    private final LoanDecisionResponseMapper mapper = new LoanDecisionResponseMapper();

    @Test
    void shouldMapPositiveDecisionResultToResponseDto() {
        var result = mapper.toDto(LoanDecisionResult.positive(new LoanOffer(7200, 24)));

        assertThat(result.decision()).isEqualTo("POSITIVE");
        assertThat(result.approvedAmount()).isEqualTo(7200);
        assertThat(result.approvedPeriodMonths()).isEqualTo(24);
        assertThat(result.reason()).isEqualTo("APPROVED");
    }

    @Test
    void shouldMapNegativeDecisionResultToResponseDtoWithNullOfferFields() {
        var result = mapper.toDto(LoanDecisionResult.negative(DecisionReason.NO_SUITABLE_OFFER_FOUND));

        assertThat(result.decision()).isEqualTo("NEGATIVE");
        assertThat(result.approvedAmount()).isNull();
        assertThat(result.approvedPeriodMonths()).isNull();
        assertThat(result.reason()).isEqualTo("NO_SUITABLE_OFFER_FOUND");
    }
}
