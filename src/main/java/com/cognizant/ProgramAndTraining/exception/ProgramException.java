package com.cognizant.ProgramAndTraining.exception;

import org.springframework.http.HttpStatus;

public class ProgramException extends RuntimeException {

    private final HttpStatus status;

    public ProgramException(String message) {
        super(message);
        this.status = HttpStatus.BAD_REQUEST;
    }

    public ProgramException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}