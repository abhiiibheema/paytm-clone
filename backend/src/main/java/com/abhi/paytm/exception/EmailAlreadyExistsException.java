package com.abhi.paytm.exception;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String userEmailAlreadyExist) {
        super(userEmailAlreadyExist);
    }
}
