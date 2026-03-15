package com.miloszpodsiadly.loandecision.domain.exception;

public class InvalidCustomerProfileException extends RuntimeException {

    public InvalidCustomerProfileException(String message) {
        super(message);
    }
}
