package com.miloszpodsiadly.loandecision.unit.domain.service;

import com.miloszpodsiadly.loandecision.domain.model.CustomerProfile;
import com.miloszpodsiadly.loandecision.domain.model.CustomerStatus;
import com.miloszpodsiadly.loandecision.domain.model.LoanOffer;
import com.miloszpodsiadly.loandecision.domain.model.LoanRequest;
import com.miloszpodsiadly.loandecision.domain.model.PersonalCode;
import com.miloszpodsiadly.loandecision.domain.service.CreditScoreCalculator;
import com.miloszpodsiadly.loandecision.domain.service.LoanOfferCalculator;
import com.miloszpodsiadly.loandecision.domain.service.SelectedPeriodFirstOfferSelectionStrategy;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class SelectedPeriodFirstOfferSelectionStrategyTest {

    private final SelectedPeriodFirstOfferSelectionStrategy strategy =
            new SelectedPeriodFirstOfferSelectionStrategy(new LoanOfferCalculator(new CreditScoreCalculator()));

    @Test
    void shouldReturnMaximumAmountForSelectedPeriodWhenSelectedPeriodIsValid() {
        CustomerProfile customerProfile = new CustomerProfile(new PersonalCode("49002010987"), CustomerStatus.ACTIVE, 300);
        LoanRequest loanRequest = new LoanRequest(new PersonalCode("49002010987"), 2000, 12);

        Optional<LoanOffer> result = strategy.selectOffer(customerProfile, loanRequest);

        assertThat(result)
                .isPresent()
                .get()
                .extracting(LoanOffer::getApprovedAmount, LoanOffer::getApprovedPeriodMonths)
                .containsExactly(3600, 12);
    }

    @Test
    void shouldFallbackToBestAlternativePeriodWhenSelectedPeriodHasNoOffer() {
        CustomerProfile customerProfile = new CustomerProfile(new PersonalCode("49002010976"), CustomerStatus.ACTIVE, 100);
        LoanRequest loanRequest = new LoanRequest(new PersonalCode("49002010976"), 2000, 12);

        Optional<LoanOffer> result = strategy.selectOffer(customerProfile, loanRequest);

        assertThat(result)
                .isPresent()
                .get()
                .extracting(LoanOffer::getApprovedAmount, LoanOffer::getApprovedPeriodMonths)
                .containsExactly(6000, 60);
    }
}
