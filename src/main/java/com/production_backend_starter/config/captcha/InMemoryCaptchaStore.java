package com.production_backend_starter.config.captcha;

import com.production_backend_starter.payload.captcha.CaptchaData;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryCaptchaStore implements CaptchaStore{

    private final Map<String, CaptchaData> store = new ConcurrentHashMap<>();

    @Override
    public CaptchaData get(String token) {
        return store.get(token);
    }

    @Override
    public void put(String token, CaptchaData data) {
        store.put(token, data);
    }

    @Override
    public void remove(String token) {
        store.remove(token);
    }
}
