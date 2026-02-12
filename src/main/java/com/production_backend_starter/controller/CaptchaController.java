package com.production_backend_starter.controller;

import com.production_backend_starter.annotation.VerifyCaptcha;
import com.production_backend_starter.responseObject.AllApiResponse;
import com.production_backend_starter.service.CaptchaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/captcha")
@RequiredArgsConstructor
@Slf4j
public class CaptchaController {

    private final CaptchaService captchaService;

    @GetMapping("/text")
    public HttpEntity<?> generateTextCaptcha() {
        log.info("Generating text captcha");
        return captchaService.generateTextCaptcha();
    }

    @GetMapping("/math")
    public HttpEntity<?> generateMathCaptcha() {
        log.info("Generating math captcha");
        return captchaService.generateMathCaptcha();
    }

    @GetMapping("/test-verify-captcha")
    @VerifyCaptcha
    @Operation(
            summary = "Test API with Captcha verification",
            description = "This endpoint requires captcha verification headers",
            parameters = {
                    @Parameter(
                            name = "X-Captcha-Token",
                            description = "Captcha token returned by /captcha endpoint",
                            required = true,
                            in = ParameterIn.HEADER
                    ),
                    @Parameter(
                            name = "X-Captcha-Answer",
                            description = "Answer for the captcha challenge",
                            required = true,
                            in = ParameterIn.HEADER
                    )
            },
            responses = {
                    @ApiResponse(responseCode = "200", description = "Captcha verified successfully and accessed protected resource"),
                    @ApiResponse(responseCode = "400", description = "Missing, token expired or invalid captcha headers")
            }
    )
    public HttpEntity<?> testVerifyCaptcha() {
        return AllApiResponse.successResponse("Captcha verified successfully and accessed protected resource");
    }
}
