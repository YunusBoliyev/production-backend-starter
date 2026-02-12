package com.production_backend_starter.controller;

import com.production_backend_starter.payload.LoginDto;
import com.production_backend_starter.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public HttpEntity<?> login(@RequestBody @Valid LoginDto loginDto) {
        log.info("Login Request for username: {}", loginDto.username());
        return authService.login(loginDto);
    }

    @PostMapping("/refresh")
    public HttpEntity<?> refreshToken(@RequestHeader("Refresh-Token") String refreshToken) {
        log.info("Refresh Token Request");
        return authService.refreshToken(refreshToken);
    }
}
