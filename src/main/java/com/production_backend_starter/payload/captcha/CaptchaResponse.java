package com.production_backend_starter.payload.captcha;

public record CaptchaResponse(String image,
                              String token) {
}
