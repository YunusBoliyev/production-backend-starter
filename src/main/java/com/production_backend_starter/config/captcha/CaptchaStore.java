package com.production_backend_starter.config.captcha;

import com.production_backend_starter.payload.captcha.CaptchaData;

public interface CaptchaStore {
    CaptchaData get(String token);

    void put(String token, CaptchaData data);

    void remove(String token);
}
