package com.miloszpodsiadly.loandecision.unit.domain.exception;

import com.miloszpodsiadly.loandecision.domain.exception.CustomerNotFoundException;
import com.miloszpodsiadly.loandecision.domain.exception.InvalidCustomerProfileException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ExceptionsTest {

    @Test
    void shouldExposeCustomerNotFoundMessage() {
        var exception = new CustomerNotFoundException("missing");

        assertThat(exception).hasMessage("missing");
    }

    @Test
    void shouldExposeInvalidCustomerProfileMessage() {
        var exception = new InvalidCustomerProfileException("invalid");

        assertThat(exception).hasMessage("invalid");
    }
}
