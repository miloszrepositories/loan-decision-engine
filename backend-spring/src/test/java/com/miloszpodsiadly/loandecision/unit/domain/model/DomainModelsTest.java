package com.miloszpodsiadly.loandecision.unit.domain.model;

import com.miloszpodsiadly.loandecision.domain.model.CustomerProfile;
import com.miloszpodsiadly.loandecision.domain.model.CustomerStatus;
import com.miloszpodsiadly.loandecision.domain.model.Decision;
import com.miloszpodsiadly.loandecision.domain.model.DecisionReason;
import com.miloszpodsiadly.loandecision.domain.model.LoanDecisionResult;
import com.miloszpodsiadly.loandecision.domain.model.LoanOffer;
import com.miloszpodsiadly.loandecision.domain.model.LoanRequest;
import com.miloszpodsiadly.loandecision.domain.model.PersonalCode;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DomainModelsTest {

    @Test
    void shouldExposePersonalCodeAndLoanRequestFields() {
        PersonalCode personalCode = new PersonalCode("49002010987");
        LoanRequest loanRequest = new LoanRequest(personalCode, 5000, 24);

        assertThat(personalCode.getValue()).isEqualTo("49002010987");
        assertThat(loanRequest.getPersonalCode()).isEqualTo(personalCode);
        assertThat(loanRequest.getRequestedAmount()).isEqualTo(5000);
        assertThat(loanRequest.getRequestedPeriodMonths()).isEqualTo(24);
    }

    @Test
    void shouldExposeCustomerProfileAndDebtFlag() {
        CustomerProfile activeProfile = new CustomerProfile(new PersonalCode("49002010987"), CustomerStatus.ACTIVE, 300);
        CustomerProfile debtProfile = new CustomerProfile(new PersonalCode("49002010965"), CustomerStatus.DEBT, null);

        assertThat(activeProfile.hasDebt()).isFalse();
        assertThat(activeProfile.getCreditModifier()).isEqualTo(300);
        assertThat(debtProfile.hasDebt()).isTrue();
    }

    @Test
    void shouldExposeLoanOfferAndPositiveDecisionResult() {
        LoanOffer offer = new LoanOffer(7200, 24);
        LoanDecisionResult result = LoanDecisionResult.positive(offer);

        assertThat(offer.getApprovedAmount()).isEqualTo(7200);
        assertThat(offer.getApprovedPeriodMonths()).isEqualTo(24);
        assertThat(result.getDecision()).isEqualTo(Decision.POSITIVE);
        assertThat(result.getLoanOffer()).isEqualTo(offer);
        assertThat(result.getReason()).isEqualTo(DecisionReason.APPROVED);
    }

    @Test
    void shouldCreateNegativeDecisionResultWithoutOffer() {
        LoanDecisionResult result = LoanDecisionResult.negative(DecisionReason.CUSTOMER_HAS_DEBT);

        assertThat(result.getDecision()).isEqualTo(Decision.NEGATIVE);
        assertThat(result.getLoanOffer()).isNull();
        assertThat(result.getReason()).isEqualTo(DecisionReason.CUSTOMER_HAS_DEBT);
    }
}
