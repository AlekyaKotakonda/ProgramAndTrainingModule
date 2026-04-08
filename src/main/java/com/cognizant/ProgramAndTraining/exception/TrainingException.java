package com.cognizant.ProgramAndTraining.exception;

import org.springframework.http.HttpStatus;

public class TrainingException extends RuntimeException {

    private final HttpStatus status;

    public TrainingException(String message) {
        super(message);
        this.status = HttpStatus.BAD_REQUEST;
    }

    public TrainingException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
