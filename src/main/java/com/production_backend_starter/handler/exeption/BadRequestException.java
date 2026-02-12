package com.production_backend_starter.handler.exeption;

import lombok.Getter;

@Getter
public class BadRequestException extends ApiException {

    private static final String DEFAULT_MESSAGE = "Bad Request";

    public BadRequestException(String message) {
        super(message != null ? message : DEFAULT_MESSAGE, 400001);
    }

    public BadRequestException(String message, Integer errorCode) {
        super(message != null ? message : DEFAULT_MESSAGE, errorCode);
    }
}
