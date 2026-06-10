package com.vijay.studentresult.exception;

public class ResultNotFoundException extends RuntimeException {
    public ResultNotFoundException(Long id) {
        super("Result not found with ID: " + id);
    }
}
