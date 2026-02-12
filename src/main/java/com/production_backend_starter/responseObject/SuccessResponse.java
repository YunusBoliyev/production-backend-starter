package com.production_backend_starter.responseObject;

import lombok.Data;

@Data
public class SuccessResponse extends ApiResponse {

    private int successCode = 200000;
    private String message;
    private Object data;

    public SuccessResponse(String message) {
        super(200);
        this.message = message;
    }

    public SuccessResponse(int status, String message) {
        super(status);
        this.message = message;
    }

    public SuccessResponse(int status, int successCode, String message) {
        super(status);
        this.successCode = successCode;
        this.message = message;
    }

    public SuccessResponse(int status, String message, Object data) {
        super(status);
        this.message = message;
        this.data = data;
    }

    public SuccessResponse(int status, int successCode, String message, Object data) {
        super(status);
        this.successCode = successCode;
        this.message = message;
        this.data = data;
    }
}
