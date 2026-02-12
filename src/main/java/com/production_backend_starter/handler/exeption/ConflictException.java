package com.production_backend_starter.handler.exeption;

import lombok.Getter;

@Getter
public class ConflictException extends ApiException {

    private static final String DEFAULT_MESSAGE = "Conflict occurred";

    public ConflictException(String message) {
        super(message != null ? message : DEFAULT_MESSAGE, 409001);
    }

    public ConflictException(String message, Integer errorCode) {
        super(message != null ? message : DEFAULT_MESSAGE, errorCode);
    }
}
