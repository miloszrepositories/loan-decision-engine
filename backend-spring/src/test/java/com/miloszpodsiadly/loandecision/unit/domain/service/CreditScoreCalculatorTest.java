package com.miloszpodsiadly.loandecision.unit.domain.service;

import com.miloszpodsiadly.loandecision.domain.service.CreditScoreCalculator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class CreditScoreCalculatorTest {

    private final CreditScoreCalculator calculator = new CreditScoreCalculator();

    @Test
    void shouldCalculateCreditScoreUsingAssignmentFormula() {
        BigDecimal result = calculator.calculate(300, 3600, 12);

        assertThat(result).isEqualByComparingTo(BigDecimal.ONE);
    }

    @Test
    void shouldReturnScoreBelowOneWhenOfferIsTooLargeForProfile() {
        BigDecimal result = calculator.calculate(100, 5000, 12);

        assertThat(result).isLessThan(BigDecimal.ONE);
    }
}
