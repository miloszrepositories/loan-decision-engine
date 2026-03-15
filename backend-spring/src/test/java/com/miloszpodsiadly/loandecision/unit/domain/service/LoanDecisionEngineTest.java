package com.miloszpodsiadly.loandecision.unit.domain.service;

import com.miloszpodsiadly.loandecision.domain.model.CustomerProfile;
import com.miloszpodsiadly.loandecision.domain.model.CustomerStatus;
import com.miloszpodsiadly.loandecision.domain.model.Decision;
import com.miloszpodsiadly.loandecision.domain.model.DecisionReason;
import com.miloszpodsiadly.loandecision.domain.model.LoanDecisionResult;
import com.miloszpodsiadly.loandecision.domain.model.LoanRequest;
import com.miloszpodsiadly.loandecision.domain.model.PersonalCode;
import com.miloszpodsiadly.loandecision.domain.service.CreditScoreCalculator;
import com.miloszpodsiadly.loandecision.domain.service.LoanDecisionEngine;
import com.miloszpodsiadly.loandecision.domain.service.LoanOfferCalculator;
import com.miloszpodsiadly.loandecision.domain.service.SelectedPeriodFirstOfferSelectionStrategy;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LoanDecisionEngineTest {

    private final LoanDecisionEngine engine = new LoanDecisionEngine(
            new SelectedPeriodFirstOfferSelectionStrategy(new LoanOfferCalculator(new CreditScoreCalculator()))
    );

    @Test
    void shouldReturnNegativeDecisionWhenCustomerHasDebt() {
        CustomerProfile customerProfile = new CustomerProfile(new PersonalCode("49002010965"), CustomerStatus.DEBT, null);
        LoanRequest loanRequest = new LoanRequest(new PersonalCode("49002010965"), 5000, 24);

        LoanDecisionResult result = engine.evaluate(customerProfile, loanRequest);

        assertThat(result.getDecision()).isEqualTo(Decision.NEGATIVE);
        assertThat(result.getReason()).isEqualTo(DecisionReason.CUSTOMER_HAS_DEBT);
        assertThat(result.getLoanOffer()).isNull();
    }

    @Test
    void shouldReturnNegativeDecisionWhenNoSuitableOfferExists() {
        CustomerProfile customerProfile = new CustomerProfile(new PersonalCode("49002010976"), CustomerStatus.ACTIVE, 10);
        LoanRequest loanRequest = new LoanRequest(new PersonalCode("49002010976"), 2000, 12);

        LoanDecisionResult result = engine.evaluate(customerProfile, loanRequest);

        assertThat(result.getDecision()).isEqualTo(Decision.NEGATIVE);
        assertThat(result.getReason()).isEqualTo(DecisionReason.NO_SUITABLE_OFFER_FOUND);
        assertThat(result.getLoanOffer()).isNull();
    }
}
