package com.miloszpodsiadly.loandecision.domain.service;

import com.miloszpodsiadly.loandecision.domain.model.CustomerProfile;
import com.miloszpodsiadly.loandecision.domain.model.LoanOffer;
import com.miloszpodsiadly.loandecision.domain.model.LoanRequest;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.Optional;
import java.util.stream.IntStream;

@Component
public class SelectedPeriodFirstOfferSelectionStrategy implements OfferSelectionStrategy {

    private static final int MIN_PERIOD = 12;
    private static final int MAX_PERIOD = 60;

    private final LoanOfferCalculator loanOfferCalculator;

    public SelectedPeriodFirstOfferSelectionStrategy(LoanOfferCalculator loanOfferCalculator) {
        this.loanOfferCalculator = loanOfferCalculator;
    }

    @Override
    public Optional<LoanOffer> selectOffer(CustomerProfile customerProfile, LoanRequest loanRequest) {
        Optional<LoanOffer> selectedPeriodOffer =
                loanOfferCalculator.calculateMaximumOffer(customerProfile, loanRequest.getRequestedPeriodMonths());
        if (selectedPeriodOffer.isPresent()) {
            return selectedPeriodOffer;
        }

        return IntStream.rangeClosed(MIN_PERIOD, MAX_PERIOD)
                .filter(period -> period != loanRequest.getRequestedPeriodMonths())
                .mapToObj(period -> loanOfferCalculator.calculateMaximumOffer(customerProfile, period))
                .flatMap(Optional::stream)
                .max(Comparator
                        .comparingInt(LoanOffer::getApprovedAmount)
                        .thenComparing(Comparator.comparingInt(LoanOffer::getApprovedPeriodMonths).reversed()))
                .map(offer -> offer);
    }
}
