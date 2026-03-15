package com.miloszpodsiadly.loandecision.api.controller;

import com.miloszpodsiadly.loandecision.api.dto.LoanDecisionRequestDto;
import com.miloszpodsiadly.loandecision.api.dto.LoanDecisionResponseDto;
import com.miloszpodsiadly.loandecision.api.mapper.LoanDecisionRequestMapper;
import com.miloszpodsiadly.loandecision.api.mapper.LoanDecisionResponseMapper;
import com.miloszpodsiadly.loandecision.application.LoanDecisionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/loan-decisions")
public class LoanDecisionController {

    private final LoanDecisionService loanDecisionService;
    private final LoanDecisionRequestMapper requestMapper;
    private final LoanDecisionResponseMapper responseMapper;

    public LoanDecisionController(
            LoanDecisionService loanDecisionService,
            LoanDecisionRequestMapper requestMapper,
            LoanDecisionResponseMapper responseMapper
    ) {
        this.loanDecisionService = loanDecisionService;
        this.requestMapper = requestMapper;
        this.responseMapper = responseMapper;
    }

    @PostMapping
    public ResponseEntity<LoanDecisionResponseDto> createDecision(
            @Valid @RequestBody LoanDecisionRequestDto requestDto
    ) {
        return ResponseEntity.ok(
                responseMapper.toDto(
                        loanDecisionService.decide(
                                requestMapper.toDomain(requestDto)
                        )
                )
        );
    }
}
