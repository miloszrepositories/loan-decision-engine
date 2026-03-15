package com.miloszpodsiadly.loandecision.domain.model;

import java.util.Objects;

public class LoanDecisionResult {

    private final Decision decision;
    private final LoanOffer loanOffer;
    private final DecisionReason reason;

    public LoanDecisionResult(Decision decision, LoanOffer loanOffer, DecisionReason reason) {
        this.decision = Objects.requireNonNull(decision, "decision must not be null");
        this.loanOffer = loanOffer;
        this.reason = Objects.requireNonNull(reason, "reason must not be null");
    }

    public static LoanDecisionResult positive(LoanOffer loanOffer) {
        return new LoanDecisionResult(Decision.POSITIVE, Objects.requireNonNull(loanOffer, "loanOffer must not be null"), DecisionReason.APPROVED);
    }

    public static LoanDecisionResult negative(DecisionReason reason) {
        return new LoanDecisionResult(Decision.NEGATIVE, null, reason);
    }

    public Decision getDecision() {
        return decision;
    }

    public LoanOffer getLoanOffer() {
        return loanOffer;
    }

    public DecisionReason getReason() {
        return reason;
    }
}
