package com.production_backend_starter.annotation.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.production_backend_starter.annotation.VerifyCaptcha;
import com.production_backend_starter.config.captcha.CaptchaStore;
import com.production_backend_starter.payload.captcha.CaptchaData;
import com.production_backend_starter.responseObject.AllApiResponse;
import com.production_backend_starter.utill.MessageUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class CaptchaInterceptor implements HandlerInterceptor {

    private final CaptchaStore captchaStore;
    private final ObjectMapper objectMapper;
    private final MessageUtil messageUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {
        if (handler instanceof HandlerMethod handlerMethod) {
            boolean needCaptcha =
                    handlerMethod.getMethodAnnotation(VerifyCaptcha.class) != null ||
                            handlerMethod.getBeanType().isAnnotationPresent(VerifyCaptcha.class);

            if (needCaptcha) {
                String token = request.getHeader("X-Captcha-Token");
                String answer = request.getHeader("X-Captcha-Answer");

                if (token == null || answer == null) {
                    return writeError(response, 400, 400010, messageUtil.getMessage("validation.captcha.header.missing"));
                }

                CaptchaData captchaData = captchaStore.get(token);
                if (captchaData == null || captchaData.getExpiryTime() < System.currentTimeMillis()) {
                    return writeError(response, 400, 400011, messageUtil.getMessage("validation.captcha.token.expired"));
                }
                if (!captchaData.getAnswer().equals(answer)) {
                    captchaStore.remove(token);
                    return writeError(response, 422, 422001, messageUtil.getMessage("validation.captcha.incorrect"));
                }

                captchaStore.remove(token);
            }
        }
        return true;
    }

    private boolean writeError(HttpServletResponse response, int httpStatus, int errorCode, String message) throws IOException {
        response.setStatus(httpStatus);
        response.setContentType("application/json");

        ResponseEntity<?> entity = AllApiResponse.errorResponse(httpStatus, errorCode, message);
        objectMapper.writeValue(response.getWriter(), entity.getBody());

        return false;
    }
}

