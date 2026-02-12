package com.production_backend_starter.filter.swagger;

import com.production_backend_starter.config.properties.swagger.SwaggerProperties;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Component
@RequiredArgsConstructor
@Slf4j
public class SwaggerBasicAuthFilter {

    private final SwaggerProperties swaggerProperties;

    public void doFilter(HttpServletRequest request,
                         HttpServletResponse response,
                         FilterChain chain) throws ServletException, IOException {

        String requestUri = request.getRequestURI();

        if (isRestrictedUrl(requestUri)) {
            String authHeader = request.getHeader("Authorization");

            if (authHeader != null && authHeader.startsWith("Basic ")) {
                String[] credentials = extractAndDecodeHeader(authHeader);
                if (isAuthorized(credentials[0], credentials[1])) {
                    // Foydalanuvchi to‘g‘ri — davom etamiz
                    chain.doFilter(request, response);
                    return;
                }
            }

            // Noto‘g‘ri yoki yo‘q login/parol — 401 qaytaramiz
            response.setHeader("WWW-Authenticate", "Basic realm=\"Swagger\"");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        // Agar Swagger URL bo‘lmasa — zanjirni davom ettiramiz
        chain.doFilter(request, response);
    }

    public boolean isRestrictedUrl(String requestUri) {
        return requestUri.startsWith("/api/swagger")
                || requestUri.startsWith("/api/api-docs")
                || requestUri.startsWith("/api/swagger-ui.html");
    }

    private boolean isAuthorized(String username, String password) {
        return username.equals(swaggerProperties.getUsername())
                && password.equals(swaggerProperties.getPassword());
    }

    private String[] extractAndDecodeHeader(String header) throws IOException {
        byte[] base64Token = header.substring(6).getBytes(StandardCharsets.UTF_8);
        byte[] decoded;
        try {
            decoded = Base64.getDecoder().decode(base64Token);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Failed to decode basic authentication token");
        }

        String token = new String(decoded, StandardCharsets.UTF_8);
        int delim = token.indexOf(":");

        if (delim == -1) {
            throw new RuntimeException("Invalid basic authentication token");
        }

        return new String[]{token.substring(0, delim), token.substring(delim + 1)};
    }
}