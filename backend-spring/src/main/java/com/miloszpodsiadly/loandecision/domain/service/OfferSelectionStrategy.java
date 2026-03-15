package com.miloszpodsiadly.loandecision.domain.service;

import com.miloszpodsiadly.loandecision.domain.model.CustomerProfile;
import com.miloszpodsiadly.loandecision.domain.model.LoanOffer;
import com.miloszpodsiadly.loandecision.domain.model.LoanRequest;

import java.util.Optional;

public interface OfferSelectionStrategy {

    Optional<LoanOffer> selectOffer(CustomerProfile customerProfile, LoanRequest loanRequest);
}
