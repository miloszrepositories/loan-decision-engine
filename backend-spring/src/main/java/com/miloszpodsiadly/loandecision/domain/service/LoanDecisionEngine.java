package com.miloszpodsiadly.loandecision.domain.service;

import com.miloszpodsiadly.loandecision.domain.model.CustomerProfile;
import com.miloszpodsiadly.loandecision.domain.model.DecisionReason;
import com.miloszpodsiadly.loandecision.domain.model.LoanDecisionResult;
import com.miloszpodsiadly.loandecision.domain.model.LoanRequest;
import org.springframework.stereotype.Component;

@Component
public class LoanDecisionEngine {

    private final OfferSelectionStrategy offerSelectionStrategy;

    public LoanDecisionEngine(OfferSelectionStrategy offerSelectionStrategy) {
        this.offerSelectionStrategy = offerSelectionStrategy;
    }

    public LoanDecisionResult evaluate(CustomerProfile customerProfile, LoanRequest loanRequest) {
        if (customerProfile.hasDebt()) {
            return LoanDecisionResult.negative(DecisionReason.CUSTOMER_HAS_DEBT);
        }

        return offerSelectionStrategy.selectOffer(customerProfile, loanRequest)
                .map(LoanDecisionResult::positive)
                .orElseGet(() -> LoanDecisionResult.negative(DecisionReason.NO_SUITABLE_OFFER_FOUND));
    }
}
