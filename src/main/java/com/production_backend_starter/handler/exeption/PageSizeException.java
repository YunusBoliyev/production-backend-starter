package com.production_backend_starter.handler.exeption;


import com.production_backend_starter.utill.AppConstants;

public class PageSizeException extends ApiException {

    private static final String DEFAULT_MESSAGE = "Page is start 1 and size mustn't be more than " + AppConstants.MAX_PAGE_SIZE + ". Please check it.";

    public PageSizeException(String message) {
        super(message != null ? message : DEFAULT_MESSAGE, 400001);
    }

    public PageSizeException(String message, Integer errorCode) {
        super(message != null ? message : DEFAULT_MESSAGE, errorCode);
    }
}
