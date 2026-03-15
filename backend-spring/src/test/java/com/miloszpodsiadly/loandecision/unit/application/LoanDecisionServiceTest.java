package com.miloszpodsiadly.loandecision.unit.application;

import com.miloszpodsiadly.loandecision.application.LoanDecisionService;
import com.miloszpodsiadly.loandecision.domain.model.CustomerProfile;
import com.miloszpodsiadly.loandecision.domain.model.CustomerStatus;
import com.miloszpodsiadly.loandecision.domain.model.DecisionReason;
import com.miloszpodsiadly.loandecision.domain.model.LoanDecisionResult;
import com.miloszpodsiadly.loandecision.domain.model.LoanOffer;
import com.miloszpodsiadly.loandecision.domain.model.LoanRequest;
import com.miloszpodsiadly.loandecision.domain.model.PersonalCode;
import com.miloszpodsiadly.loandecision.domain.service.LoanDecisionEngine;
import com.miloszpodsiadly.loandecision.infrastructure.registry.CustomerProfileProvider;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class LoanDecisionServiceTest {

    @Test
    void shouldFetchCustomerProfileAndDelegateToDecisionEngine() {
        CustomerProfileProvider customerProfileProvider = mock(CustomerProfileProvider.class);
        LoanDecisionEngine loanDecisionEngine = mock(LoanDecisionEngine.class);
        LoanDecisionService service = new LoanDecisionService(customerProfileProvider, loanDecisionEngine);

        LoanRequest loanRequest = new LoanRequest(new PersonalCode("49002010987"), 5000, 24);
        CustomerProfile customerProfile = new CustomerProfile(
                new PersonalCode("49002010987"),
                CustomerStatus.ACTIVE,
                300
        );
        LoanDecisionResult expectedResult = LoanDecisionResult.positive(new LoanOffer(7200, 24));

        when(customerProfileProvider.getByPersonalCode(loanRequest.getPersonalCode())).thenReturn(customerProfile);
        when(loanDecisionEngine.evaluate(customerProfile, loanRequest)).thenReturn(expectedResult);

        LoanDecisionResult result = service.decide(loanRequest);

        assertThat(result.getReason()).isEqualTo(DecisionReason.APPROVED);
        assertThat(result.getLoanOffer()).isNotNull();
        assertThat(result.getLoanOffer().getApprovedAmount()).isEqualTo(7200);
        verify(customerProfileProvider).getByPersonalCode(loanRequest.getPersonalCode());
        verify(loanDecisionEngine).evaluate(customerProfile, loanRequest);
    }
}
