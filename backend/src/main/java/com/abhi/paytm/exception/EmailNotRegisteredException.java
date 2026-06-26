package com.abhi.paytm.exception;

public class EmailNotRegisteredException extends RuntimeException {
    public EmailNotRegisteredException(String emailDoesNotExistSignUp) {
        super(emailDoesNotExistSignUp);
    }
}
