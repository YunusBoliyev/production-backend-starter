package com.production_backend_starter.handler.exeption;

import lombok.Getter;

@Getter
public class NotFoundException extends ApiException {

    private static final String DEFAULT_MESSAGE = "Not Found";

    public NotFoundException(String message) {
        super(message != null ? message : DEFAULT_MESSAGE, 404001);
    }

    public NotFoundException(String message, Integer errorCode) {
        super(message != null ? message : DEFAULT_MESSAGE, errorCode);
    }
}
