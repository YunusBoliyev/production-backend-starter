package com.production_backend_starter.payload.captcha;

public record CaptchaVerifyRequest(String token,
                                   String answer) {
}
