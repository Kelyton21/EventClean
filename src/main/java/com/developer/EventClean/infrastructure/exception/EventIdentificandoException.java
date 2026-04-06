package com.developer.EventClean.infrastructure.exception;

import org.springframework.http.HttpStatus;

public class EventIdentificandoException extends Exception {

    private final MessagemError messagenError;

    public EventIdentificandoException(String message) {
        super(message);
        this.messagenError = new MessagemError(message, HttpStatus.PRECONDITION_FAILED.name());
    }
}
