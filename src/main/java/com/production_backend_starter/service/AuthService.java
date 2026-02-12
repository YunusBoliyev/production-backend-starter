package com.production_backend_starter.service;

import com.production_backend_starter.config.properties.jwt.JWTProperties;
import com.production_backend_starter.entity.User;
import com.production_backend_starter.filter.jwt.JwtProvider;
import com.production_backend_starter.handler.exeption.BadRequestException;
import com.production_backend_starter.handler.exeption.NotFoundException;
import com.production_backend_starter.payload.LoginDto;
import com.production_backend_starter.repository.UserRepository;
import com.production_backend_starter.responseObject.AllApiResponse;
import com.production_backend_starter.utill.MessageUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final JWTProperties jwtProperties;
    private final MessageUtil messageUtil;

    public HttpEntity<?> login(LoginDto loginDto) {
        return userRepository.findByUsernameAndDeletedFalseAndEnabledTrue(loginDto.username())
                .filter(user -> passwordEncoder.matches(loginDto.password(), user.getPassword()))
                .map(user -> {
                    String accessToken = jwtProvider.generateToken(user, jwtProperties.getTokenValidityInSeconds());
                    String refreshToken = jwtProvider.generateToken(user, jwtProperties.getTokenValidityInSecondsForRefreshToken());
                    Map<String, Object> result = Map.of(
                            "accessToken", accessToken,
                            "refreshToken", refreshToken
                    );
                    return AllApiResponse.successResponse(messageUtil.getMessage("info.success"), result);
                })
                .orElseThrow(() -> {
                    log.warn("Failed login attempt for username: {}", loginDto.username());
                    throw new BadRequestException(messageUtil.getMessage("warning.login.incorrect"));
                });
    }

    public HttpEntity<?> refreshToken(String refreshToken) {
        jwtProvider.validateToken(refreshToken);
        User user = jwtProvider.getUserFromToken(refreshToken);
        if (user != null) {
            String accessToken = jwtProvider.generateToken(user, jwtProperties.getTokenValidityInSeconds());
            HashMap<String, Object> result = new HashMap<>();
            result.put("accessToken", accessToken);
            result.put("refreshToken", refreshToken);
            return AllApiResponse.successResponse("Successfully", result);
        } else {
            throw new NotFoundException(messageUtil.getMessage("warning.not.found.user"));
        }
    }
}
