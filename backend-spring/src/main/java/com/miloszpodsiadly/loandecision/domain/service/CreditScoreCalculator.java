package com.miloszpodsiadly.loandecision.domain.service;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.MathContext;

@Component
public class CreditScoreCalculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL64;

    public BigDecimal calculate(int creditModifier, int loanAmount, int loanPeriodMonths) {
        BigDecimal modifier = BigDecimal.valueOf(creditModifier);
        BigDecimal amount = BigDecimal.valueOf(loanAmount);
        BigDecimal period = BigDecimal.valueOf(loanPeriodMonths);

        return modifier.divide(amount, MATH_CONTEXT).multiply(period, MATH_CONTEXT);
    }
}
