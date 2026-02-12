package com.production_backend_starter.handler.exeption;

import lombok.Getter;

@Getter
public class JWTException extends ApiException {
    private static final String DEFAULT_MESSAGE = "Token is invalid or expired";

    public JWTException(String message) {
        super(message != null ? message : DEFAULT_MESSAGE, 401001);
    }

    public JWTException(String message, Integer errorCode) {
        super(message != null ? message : DEFAULT_MESSAGE, errorCode);
    }
}
