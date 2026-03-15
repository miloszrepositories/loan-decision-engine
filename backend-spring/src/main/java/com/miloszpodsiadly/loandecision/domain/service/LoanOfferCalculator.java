package com.miloszpodsiadly.loandecision.domain.service;

import com.miloszpodsiadly.loandecision.domain.exception.InvalidCustomerProfileException;
import com.miloszpodsiadly.loandecision.domain.model.CustomerProfile;
import com.miloszpodsiadly.loandecision.domain.model.LoanOffer;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
public class LoanOfferCalculator {

    static final int MIN_AMOUNT = 2000;
    static final int MAX_AMOUNT = 10000;

    private final CreditScoreCalculator creditScoreCalculator;

    public LoanOfferCalculator(CreditScoreCalculator creditScoreCalculator) {
        this.creditScoreCalculator = creditScoreCalculator;
    }

    public Optional<LoanOffer> calculateMaximumOffer(CustomerProfile customerProfile, int periodMonths) {
        if (customerProfile.hasDebt()) {
            return Optional.empty();
        }

        Integer creditModifier = customerProfile.getCreditModifier();
        if (creditModifier == null || creditModifier <= 0) {
            throw new InvalidCustomerProfileException("Active customer must have a positive credit modifier");
        }

        int maximumAmount = Math.min(MAX_AMOUNT, creditModifier * periodMonths);
        if (maximumAmount < MIN_AMOUNT) {
            return Optional.empty();
        }

        BigDecimal creditScore = creditScoreCalculator.calculate(creditModifier, maximumAmount, periodMonths);
        if (creditScore.compareTo(BigDecimal.ONE) < 0) {
            return Optional.empty();
        }

        return Optional.of(new LoanOffer(maximumAmount, periodMonths));
    }
}
