package com.miloszpodsiadly.loandecision.application;

import com.miloszpodsiadly.loandecision.domain.model.CustomerProfile;
import com.miloszpodsiadly.loandecision.domain.model.LoanDecisionResult;
import com.miloszpodsiadly.loandecision.domain.model.LoanRequest;
import com.miloszpodsiadly.loandecision.domain.service.LoanDecisionEngine;
import com.miloszpodsiadly.loandecision.infrastructure.registry.CustomerProfileProvider;
import org.springframework.stereotype.Service;

@Service
public class LoanDecisionService {

    private final CustomerProfileProvider customerProfileProvider;
    private final LoanDecisionEngine loanDecisionEngine;

    public LoanDecisionService(CustomerProfileProvider customerProfileProvider, LoanDecisionEngine loanDecisionEngine) {
        this.customerProfileProvider = customerProfileProvider;
        this.loanDecisionEngine = loanDecisionEngine;
    }

    public LoanDecisionResult decide(LoanRequest loanRequest) {
        CustomerProfile customerProfile = customerProfileProvider.getByPersonalCode(loanRequest.getPersonalCode());
        return loanDecisionEngine.evaluate(customerProfile, loanRequest);
    }
}
