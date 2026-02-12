package com.production_backend_starter.filter;

import com.production_backend_starter.filter.jwt.JwtFilter;
import com.production_backend_starter.filter.swagger.SwaggerBasicAuthFilter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class OncePerRequestCustomFilter extends OncePerRequestFilter {

    private final SwaggerBasicAuthFilter swaggerBasicAuthFilter;
    private final JwtFilter jwtFilter;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String requestUri = request.getRequestURI();

        if (swaggerBasicAuthFilter.isRestrictedUrl(requestUri)) {
            // Swagger uchun Basic Auth
            swaggerBasicAuthFilter.doFilter(request, response, filterChain);
        } else {
            // Qolganlar uchun JWT tekshiruvi
            jwtFilter.doFilter(request, response, filterChain);
        }
    }
}
