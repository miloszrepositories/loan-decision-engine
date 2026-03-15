package com.miloszpodsiadly.loandecision.api.mapper;

import com.miloszpodsiadly.loandecision.api.dto.LoanDecisionResponseDto;
import com.miloszpodsiadly.loandecision.domain.model.LoanDecisionResult;
import com.miloszpodsiadly.loandecision.domain.model.LoanOffer;
import org.springframework.stereotype.Component;

@Component
public class LoanDecisionResponseMapper {

    public LoanDecisionResponseDto toDto(LoanDecisionResult decisionResult) {
        LoanOffer loanOffer = decisionResult.getLoanOffer();
        return new LoanDecisionResponseDto(
                decisionResult.getDecision().name(),
                loanOffer != null ? loanOffer.getApprovedAmount() : null,
                loanOffer != null ? loanOffer.getApprovedPeriodMonths() : null,
                decisionResult.getReason().name()
        );
    }
}
