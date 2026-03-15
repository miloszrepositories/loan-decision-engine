package com.miloszpodsiadly.loandecision.unit.api.dto;

import com.miloszpodsiadly.loandecision.api.dto.LoanDecisionRequestDto;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LoanDecisionRequestDtoValidationTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void shouldPassValidationForValidRequest() {
        var violations = validator.validate(new LoanDecisionRequestDto("49002010987", 5000, 24));

        assertThat(violations).isEmpty();
    }

    @Test
    void shouldFailValidationForInvalidRequest() {
        var violations = validator.validate(new LoanDecisionRequestDto("123", 1000, 10));

        assertThat(violations).hasSize(3);
    }
}
