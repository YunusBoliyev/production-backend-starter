package com.production_backend_starter.responseObject;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.production_backend_starter.utill.AppConstants;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
@Slf4j
public class ApiResponse {

    private final String path = getCurrentRequestPath();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = AppConstants.DEFAULT_LOG_TIME_FORMAT)
    private final LocalDateTime timestamp = LocalDateTime.now();

    private final int status;

    protected ApiResponse() {
        this.status = 200;
        log();
    }

    protected ApiResponse(int status) {
        this.status = status;
        log();
    }

    private void log() {
        String time = DateTimeFormatter.ofPattern(AppConstants.DEFAULT_LOG_TIME_FORMAT).format(timestamp);
        String icon;
        if (status >= 200 && status < 300) {
            icon = "✅";
        } else if (status >= 400 && status < 500) {
            icon = "⚠️";
        } else if (status >= 500) {
            icon = "❌";
        } else {
            icon = "ℹ️";
        }

        if (status >= 200 && status < 300) {
            log.info("{} Response created; Path: {}; Status: {}; Time: {}.", icon, path, status, time);
        } else if (status >= 400 && status < 500) {
            log.warn("{} Response created; Path: {}; Status: {}; Time: {}.", icon, path, status, time);
        } else if (status >= 500 && status < 600) {
            log.error("{} Response created; Path: {}; Status: {}; Time: {}.", icon, path, status, time);
        } else {
            log.debug("{} Response created; Path: {}; Status: {}; Time: {}.", icon, path, status, time);
        }
    }

    private static String getCurrentRequestPath() {
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        if (requestAttributes instanceof ServletRequestAttributes servletRequestAttributes) {
            HttpServletRequest request = servletRequestAttributes.getRequest();
            String queryString = request.getQueryString();
            if (queryString != null) {
                return request.getRequestURI() + "?" + queryString;
            }
            return request.getRequestURI();
        }
        return "unknown";
    }
}
