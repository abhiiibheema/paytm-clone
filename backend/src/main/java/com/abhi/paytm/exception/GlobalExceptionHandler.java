package com.abhi.paytm.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<?> handelEmailExist(EmailAlreadyExistsException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("msg", ex.getMessage()));
    }

    @ExceptionHandler(WrongCredentialsException.class)
    public ResponseEntity<?> wrongCredentailsException(WrongCredentialsException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("msg", ex.getMessage()));
    }

    @ExceptionHandler(EmailNotRegisteredException.class)
    public ResponseEntity<?> emailNotRegistered(EmailNotRegisteredException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("msg", ex.getMessage()));
    }
}


