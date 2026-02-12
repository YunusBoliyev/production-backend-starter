package com.production_backend_starter.responseObject;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

@Slf4j
public class AllApiResponse {

    public static ResponseEntity<?> createResponse(String message) {
        int status = 201;
        log.info("Successfully create. Response message: {}", message);
        return ResponseEntity.status(status).body(new SuccessResponse(status, 201000, message));
    }

    public static ResponseEntity<?> createResponse(String message, Object data) {
        int status = 201;
        log.info("Successfully create. Response message: {}.", message);
        return ResponseEntity.status(status).body(new SuccessResponse(status, 201000, message, data));
    }

    public static ResponseEntity<?> successResponse(String message) {
        int status = 200;
        log.info("Successfully. Response message: {}", message);
        return ResponseEntity.ok(new SuccessResponse(status, message));
    }

    public static ResponseEntity<?> successResponse(int successCode, String message) {
        int status = 200;
        log.info("Successfully. Response message: {}", message);
        return ResponseEntity.ok(new SuccessResponse(status, successCode, message));
    }

    public static ResponseEntity<?> successResponse(String message, Object data) {
        int status = 200;
        log.info("Successfully. Response message: {}.", message);
        return ResponseEntity.ok(new SuccessResponse(status, message, data));
    }

    public static ResponseEntity<?> successResponse(int successCode, String message, Object data) {
        int status = 200;
        log.info("Successfully. Response message: {}.", message);
        return ResponseEntity.ok(new SuccessResponse(status, successCode, message, data));
    }

    public static ResponseEntity<?> successResponse(String message, Page<?> data, int page, int size) {
        int status = 200;
        log.info("Successfully. Response message: {}.", message);
        return ResponseEntity.ok(new SuccessResponse(status, message, new DataWithPage(data, page, size)));
    }

    public static ResponseEntity<?> deleteResponse(String message) {
        int status = 204;
        log.info("Successfully delete. Response message: {}", message);
        return ResponseEntity.status(status).body(new SuccessResponse(status, message));
    }

    public static ResponseEntity<?> errorResponse(Integer status, int errorCode, String message) {
        if (status >= 400 && status < 500) {
            log.warn("Error. Response message: {}. errorCode: {}", message, errorCode);
        } else if (status >= 500 && status < 600) {
            log.error("Error. Response message: {}. errorCode: {}", message, errorCode);
        } else {
            log.debug("Error. Response message: {}. errorCode: {}", message, errorCode);
        }
        return ResponseEntity.status(status).body(new ErrorResponse(status, errorCode, message));
    }

    public static ResponseEntity<?> errorResponse(Integer status, int errorCode, String message, Object details) {
        if (status >= 400 && status < 500) {
            log.warn("Error. Response message: {}. errorCode: {}", message, errorCode);
        } else if (status >= 500 && status < 600) {
            log.error("Error. Response message: {}. errorCode: {}", message, errorCode);
        } else {
            log.debug("Error. Response message: {}. errorCode: {}", message, errorCode);
        }
        return ResponseEntity.status(status).body(new ErrorResponse(status, errorCode, message, details));
    }
}
