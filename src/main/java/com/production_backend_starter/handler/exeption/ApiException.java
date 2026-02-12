package com.production_backend_starter.handler.exeption;

import lombok.Getter;

@Getter
public class ApiException extends  RuntimeException {

    private final Integer errorCode;

    public ApiException(String message, Integer errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
}
