package com.production_backend_starter.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.production_backend_starter.filter.OncePerRequestCustomFilter;
import com.production_backend_starter.responseObject.AllApiResponse;
import com.production_backend_starter.service.MyUserdetailsService;
import com.production_backend_starter.utill.MessageUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    public static final String[] IGNORE = {
            "/auth/**",
            "/region/select",
            "/district/select",
            "/captcha/**",
            "/v3/api-docs/**",
            "/swagger-ui/**",
            "/swagger-ui.html"
    };

    private final MyUserdetailsService userDetailsService;
    private final CorsConfigurationSource corsConfigurationSource; // bu WebConfig'dan olinadi
    private final OncePerRequestCustomFilter oncePerRequestCustomFilter;
    private final ObjectMapper objectMapper;
    private final MessageUtil messageUtil;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource)) // bu yerda o'zimiz yozgan cors configni qo'ydik
                .csrf(AbstractHttpConfigurer::disable) // CSRF ni o'chirish
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // Session boshqaruvi
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers(IGNORE).permitAll() // Hammasiga ruxsat berish
                        .anyRequest().authenticated() // Boshqa so'rovlarni autentifikatsiya qilish
                )
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint((request, response, authException) -> { // Token yo'q bo'lsa, 401
                            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                            response.setContentType("application/json");
                            ResponseEntity<?> responseEntity = AllApiResponse.errorResponse(HttpStatus.UNAUTHORIZED.value(), 401000, messageUtil.getMessage("warning.unauthorized"));
                            response.getWriter().write(objectMapper.writeValueAsString(responseEntity.getBody()));
                        })
                        .accessDeniedHandler((request, response, accessDeniedException) -> { // Ruxsat yo'q bo'lsa, 403
                            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                            response.setContentType("application/json");
                            ResponseEntity<?> responseEntity = AllApiResponse.errorResponse(HttpStatus.FORBIDDEN.value(), 403000, messageUtil.getMessage("warning.forbidden"));
                            response.getWriter().write(objectMapper.writeValueAsString(responseEntity.getBody()));
                        })
                );

        // JWT filter faqat autentifikatsiya kerak bo'lgan yo'llar uchun ishlaydi
        http.addFilterBefore(oncePerRequestCustomFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
