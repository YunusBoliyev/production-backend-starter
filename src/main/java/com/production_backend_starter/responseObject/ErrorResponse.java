package com.production_backend_starter.responseObject;

import lombok.Data;

@Data
public class ErrorResponse extends ApiResponse {
    private int errorCode;
    private String message;
    private Object details;

    public ErrorResponse(int status, int errorCode, String message) {
        super(status);
        this.errorCode = errorCode;
        this.message = message;
    }

    public ErrorResponse(int status, int errorCode, String message, Object details) {
        super(status);
        this.errorCode = errorCode;
        this.message = message;
        this.details = details;
    }
}
