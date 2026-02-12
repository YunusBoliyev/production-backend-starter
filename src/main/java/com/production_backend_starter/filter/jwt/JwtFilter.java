package com.production_backend_starter.filter.jwt;

import com.production_backend_starter.entity.User;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtFilter {

    private final JwtProvider jwtProvider;

    public void doFilter(HttpServletRequest request,
                         HttpServletResponse response,
                         FilterChain filterChain) throws IOException, ServletException {

        final String token = getTokenFromRequest(request);
        if (token != null) {
            User user = getUserFromToken(token);
            if (user != null) {
                if (!user.isAccountNonExpired()) {
                    log.warn("User Expired");
                } else if (!user.isAccountNonLocked()) {
                    log.warn("User Locked");
                } else if (!user.isCredentialsNonExpired()) {
                    log.warn("User Credential expired");
                } else if (!user.isEnabled()) {
                    log.warn("User Disabled");
                } else {
                    UsernamePasswordAuthenticationToken authenticationToken =
                            new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                }
            }
        }

        // JWT filter har doim keyingi filter yoki controllerga o‘tadi
        filterChain.doFilter(request, response);
    }

    private User getUserFromToken(String token) {
        if (jwtProvider.validateToken(token)) {
            return jwtProvider.getUserFromToken(token);
        }
        return null;
    }

    private String getTokenFromRequest(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        return (token != null && token.startsWith("Bearer ")) ? token.substring(7) : null;
    }
}
