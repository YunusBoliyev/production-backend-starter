package com.production_backend_starter.handler.exeption;

import lombok.Getter;

@Getter
public class MultipartFileException extends ApiException {

    private static final String DEFAULT_MESSAGE = "Multipart file exception";

    public MultipartFileException(String message) {
        super(message != null ? message : DEFAULT_MESSAGE, 500001);
    }

    public MultipartFileException(String message, Integer errorCode) {
        super(message != null ? message : DEFAULT_MESSAGE, errorCode);
    }
}
