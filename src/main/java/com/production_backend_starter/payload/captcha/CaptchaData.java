package com.production_backend_starter.payload.captcha;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CaptchaData {

    private final String answer;
    private final long expiryTime; // millisekundlarda
}
