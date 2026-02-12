package com.production_backend_starter.filter.jwt;

import com.production_backend_starter.config.properties.jwt.JWTProperties;
import com.production_backend_starter.entity.User;
import com.production_backend_starter.handler.exeption.JWTException;
import com.production_backend_starter.repository.UserRepository;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class JwtProvider {

    private final UserRepository userRepo;
    private final JWTProperties jwtProperties;

    public String generateToken(User user, Long expireDateSecond) {
        Date issueDate = new Date();
        Date expireDate = new Date(issueDate.getTime() + (expireDateSecond * 1000));
        return Jwts.builder()
                .subject(user.getId().toString())
                .issuedAt(issueDate)
                .expiration(expireDate)
                .signWith(getSecretKey())
                .compact();
    }

    private SecretKey getSecretKey() {
        byte[] keyBytes = Decoders.BASE64.decode(jwtProperties.getSecretKey());
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(token);
            return true;
        } catch (ExpiredJwtException e) {
            log.warn("Token expired");
            throw new JWTException("Token has expired");
        } catch (MalformedJwtException malformedJwtException) {
            log.warn("Token not valid");
            throw new JWTException("Token not valid");
        } catch (SignatureException s) {
            log.warn("Key not valid");
            throw new JWTException("Key not valid");
        } catch (UnsupportedJwtException unsupportedJwtException) {
            log.warn("Token was not expected");
            throw new JWTException("Token was not expected");
        } catch (IllegalArgumentException ex) {
            log.warn("Token is null or empty");
            throw new JWTException("Token is null or empty");
        }
    }

    public User getUserFromToken(String token) {
        String userId = Jwts.
                parser().
                verifyWith(getSecretKey()).
                build().
                parseSignedClaims(token).
                getPayload().
                getSubject();

        Optional<User> userOptional = userRepo.findByIdAndDeletedFalse(Long.valueOf(userId));
        return userOptional.orElse(null);
    }
}
