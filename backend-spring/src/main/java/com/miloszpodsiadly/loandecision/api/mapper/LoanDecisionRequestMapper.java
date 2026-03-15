package com.miloszpodsiadly.loandecision.api.mapper;

import com.miloszpodsiadly.loandecision.api.dto.LoanDecisionRequestDto;
import com.miloszpodsiadly.loandecision.domain.model.LoanRequest;
import com.miloszpodsiadly.loandecision.domain.model.PersonalCode;
import org.springframework.stereotype.Component;

@Component
public class LoanDecisionRequestMapper {

    public LoanRequest toDomain(LoanDecisionRequestDto requestDto) {
        return new LoanRequest(
                new PersonalCode(requestDto.personalCode()),
                requestDto.loanAmount(),
                requestDto.loanPeriodMonths()
        );
    }
}
