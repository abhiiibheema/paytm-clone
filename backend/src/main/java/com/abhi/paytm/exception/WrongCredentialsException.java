package com.abhi.paytm.exception;

public class WrongCredentialsException extends RuntimeException{
    public WrongCredentialsException(String passwordDoesNotMatch) {
        super(passwordDoesNotMatch);
    }
}
