package com.production_backend_starter.handler;

import com.production_backend_starter.handler.exeption.*;
import com.production_backend_starter.responseObject.AllApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /* ===========================
       1. 404 – Endpoint Not Found
       =========================== */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<?> handleNoResourceFoundException(NoResourceFoundException ex) {
        return AllApiResponse.errorResponse(
                HttpStatus.NOT_FOUND.value(),
                404100,
                "Endpoint not found"
        );
    }

    /* ===========================
       2. 405 – Method Not Allowed
       =========================== */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<?> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex) {
        String message = "Method " + ex.getMethod() + " not allowed for this endpoint";
        return AllApiResponse.errorResponse(
                HttpStatus.METHOD_NOT_ALLOWED.value(),
                405100,
                message
        );
    }

    /* ===========================
       3) 415 – Unsupported Media Type
       =========================== */
    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<?> handleMediaTypeNotSupported(HttpMediaTypeNotSupportedException ex) {
        return AllApiResponse.errorResponse(
                HttpStatus.UNSUPPORTED_MEDIA_TYPE.value(),
                415100,
                "Unsupported media type"
        );
    }

    /* ===========================
       4) 400 – Missing Request Params
       =========================== */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<?> handleMissingParam(MissingServletRequestParameterException ex) {
        return AllApiResponse.errorResponse(
                HttpStatus.BAD_REQUEST.value(),
                400101,
                "Missing required parameter: " + ex.getParameterName()
        );
    }

    /* ===========================
       5) 400 – Type mismatch (?id=abc -> long)
       =========================== */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<?> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return AllApiResponse.errorResponse(
                HttpStatus.BAD_REQUEST.value(),
                400102,
                "Invalid value for parameter: " + ex.getName()
        );
    }

    /* ===========================
       6) 400 – Invalid JSON / unreadable request
       =========================== */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<?> handleNotReadable(HttpMessageNotReadableException ex) {
        return AllApiResponse.errorResponse(
                HttpStatus.BAD_REQUEST.value(),
                400103,
                "Invalid request payload"
        );
    }

    /* ===========================
       7) 403 – Access Denied
       =========================== */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<?> handleAccessDeniedException(AccessDeniedException ex) {
        return AllApiResponse.errorResponse(
                HttpStatus.FORBIDDEN.value(),
                403100,
                "You do not have permission to perform this action"
        );
    }

    /* ===========================
       8) 400 – Validation (DTO errors)
       =========================== */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationExceptions(MethodArgumentNotValidException ex) {

        List<Map<String, String>> errorList = new ArrayList<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            Map<String, String> err = new HashMap<>();
            err.put("key", error.getField()); // Xato qilgan maydon nomi
            err.put("message", error.getDefaultMessage()); // Xato xabari
            errorList.add(err);
        });

        return AllApiResponse.errorResponse(
                HttpStatus.BAD_REQUEST.value(),
                400100,
                "Validation error",
                errorList
        );
    }

    /* ===========================
       9) Custom Exceptions (sening exceptionlaring)
       =========================== */
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<?> handleConflictException(ConflictException ex) {
        return AllApiResponse.errorResponse(HttpStatus.CONFLICT.value(), ex.getErrorCode(), ex.getMessage());
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<?> handleNotFoundException(NotFoundException ex) {
        return AllApiResponse.errorResponse(HttpStatus.NOT_FOUND.value(), ex.getErrorCode(), ex.getMessage());
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<?> handleBadRequestException(BadRequestException ex) {
        return AllApiResponse.errorResponse(HttpStatus.BAD_REQUEST.value(), ex.getErrorCode(), ex.getMessage());
    }

    @ExceptionHandler(MultipartFileException.class)
    public ResponseEntity<?> handleMultipartFileException(MultipartFileException ex) {
        return AllApiResponse.errorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getErrorCode(), ex.getMessage());
    }

    @ExceptionHandler(JWTException.class)
    public ResponseEntity<?> handleJWTException(JWTException ex) {
        return AllApiResponse.errorResponse(HttpStatus.UNAUTHORIZED.value(), ex.getErrorCode(), ex.getMessage());
    }

    @ExceptionHandler(PageSizeException.class)
    public ResponseEntity<?> handlePageSizeException(PageSizeException ex) {
        return AllApiResponse.errorResponse(
                HttpStatus.BAD_REQUEST.value(),
                ex.getErrorCode(),
                ex.getMessage());
    }


    /* ===========================
   10) 500 – FALLBACK (eng pastda!)
   =========================== */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleAllExceptions(Exception ex, HttpServletRequest req) {
        // Clientga ichki xatoni chiqarmaymiz, logga yozamiz
        log.error("Unhandled exception: {} {} -> {}", req.getMethod(), req.getRequestURI(), ex.getMessage(), ex);

        return AllApiResponse.errorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                500100,
                "Internal server error"
        );
    }
}
