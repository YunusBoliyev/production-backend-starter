package com.production_backend_starter.service;

import com.google.code.kaptcha.impl.DefaultKaptcha;
import com.production_backend_starter.config.captcha.CaptchaStore;
import com.production_backend_starter.payload.captcha.CaptchaData;
import com.production_backend_starter.payload.captcha.CaptchaResponse;
import com.production_backend_starter.responseObject.AllApiResponse;
import com.production_backend_starter.utill.MessageUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CaptchaService {

    private final DefaultKaptcha captchaProducer;
    private final CaptchaStore captchaStore;
    private final MessageUtil messageUtil;

    private final long CAPTCHA_EXPIRATION_TIME_MS = 2 * 60 * 1000; // 2 daqiqa

    public HttpEntity<?> generateTextCaptcha() {
        try {
            String text = captchaProducer.createText();
            BufferedImage image = captchaProducer.createImage(text);

            // token yaratamiz
            String token = UUID.randomUUID().toString();
            captchaStore.put(token, new CaptchaData(text, System.currentTimeMillis() + CAPTCHA_EXPIRATION_TIME_MS));

            // PNG -> Base64
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "png", baos);
            String base64Image = Base64.getEncoder().encodeToString(baos.toByteArray());
            return AllApiResponse.successResponse(messageUtil.getMessage("info.success.generated.captcha"),
                    new CaptchaResponse("data:image/png;base64," + base64Image, token));
        } catch (IOException e) {
            log.error("Error generating captcha", e.getMessage());
            return AllApiResponse.errorResponse(500, 500001, messageUtil.getMessage("error.generated.captcha"));
        }
    }

    public HttpEntity<?> generateMathCaptcha() {
        try {
            Random random = new Random();
            int a = 1 + random.nextInt(9);
            int b = 1 + random.nextInt(9);

            // faqat qo‘shish va ayirishni tanlaymiz
            char operator = random.nextBoolean() ? '+' : '-';

            // agar ayirish bo‘lsa va b > a bo‘lsa, ularni joyini almashtiramiz
            if (operator == '-' && b > a) {
                int temp = a;
                a = b;
                b = temp;
            }

            int result = (operator == '+') ? (a + b) : (a - b);

            String expression = a + " " + operator + " " + b + " = ?";

            // Rasm yaratish
            BufferedImage image = new BufferedImage(150, 75, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = image.createGraphics();
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, 150, 75);
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString(expression, 20, 50);
            g.dispose();

            String token = UUID.randomUUID().toString();
            captchaStore.put(token, new CaptchaData(String.valueOf(result), System.currentTimeMillis() + CAPTCHA_EXPIRATION_TIME_MS));

            // PNG -> Base64
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "png", baos);
            String base64Image = Base64.getEncoder().encodeToString(baos.toByteArray());

            return AllApiResponse.successResponse(messageUtil.getMessage("info.success.generated.captcha"),
                    new CaptchaResponse("data:image/png;base64," + base64Image, token));
        } catch (IOException e) {
            log.error("Error generating math captcha", e.getMessage());
            return AllApiResponse.errorResponse(500, 500002, messageUtil.getMessage("error.generated.captcha"));
        }
    }
}
