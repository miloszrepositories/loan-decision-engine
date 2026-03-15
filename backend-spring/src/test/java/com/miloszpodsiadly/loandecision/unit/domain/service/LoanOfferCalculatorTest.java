package com.miloszpodsiadly.loandecision.unit.domain.service;

import com.miloszpodsiadly.loandecision.domain.model.CustomerProfile;
import com.miloszpodsiadly.loandecision.domain.model.CustomerStatus;
import com.miloszpodsiadly.loandecision.domain.model.LoanOffer;
import com.miloszpodsiadly.loandecision.domain.model.PersonalCode;
import com.miloszpodsiadly.loandecision.domain.service.CreditScoreCalculator;
import com.miloszpodsiadly.loandecision.domain.service.LoanOfferCalculator;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class LoanOfferCalculatorTest {

    private final LoanOfferCalculator calculator = new LoanOfferCalculator(new CreditScoreCalculator());

    @Test
    void shouldReturnEmptyWhenCustomerHasDebt() {
        CustomerProfile customerProfile = new CustomerProfile(new PersonalCode("49002010965"), CustomerStatus.DEBT, null);

        Optional<LoanOffer> result = calculator.calculateMaximumOffer(customerProfile, 24);

        assertThat(result).isEmpty();
    }

    @Test
    void shouldCapApprovedAmountAtTenThousand() {
        CustomerProfile customerProfile = new CustomerProfile(new PersonalCode("49002010998"), CustomerStatus.ACTIVE, 1000);

        Optional<LoanOffer> result = calculator.calculateMaximumOffer(customerProfile, 12);

        assertThat(result)
                .isPresent()
                .get()
                .extracting(LoanOffer::getApprovedAmount, LoanOffer::getApprovedPeriodMonths)
                .containsExactly(10000, 12);
    }

    @Test
    void shouldReturnEmptyWhenCalculatedAmountFallsBelowMinimum() {
        CustomerProfile customerProfile = new CustomerProfile(new PersonalCode("49002010976"), CustomerStatus.ACTIVE, 100);

        Optional<LoanOffer> result = calculator.calculateMaximumOffer(customerProfile, 12);

        assertThat(result).isEmpty();
    }
}
