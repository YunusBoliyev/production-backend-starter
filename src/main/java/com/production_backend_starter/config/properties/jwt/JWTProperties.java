package com.production_backend_starter.config.properties.jwt;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Objects;

@Data
@ConfigurationProperties(prefix = "application.jwt")
public class JWTProperties {

    private String secretKey;
    private Long tokenValidityInHour;
    private Long tokenValidityInHourForRefreshToken;

    public long getTokenValidityInSeconds() {
        return Objects.nonNull(this.tokenValidityInHour) ? this.tokenValidityInHour * 60 * 60 : 0;
    }

    public long getTokenValidityInSecondsForRefreshToken() {
        return Objects.nonNull(this.tokenValidityInHourForRefreshToken) ? this.tokenValidityInHourForRefreshToken * 60 * 60 : 0;
    }
}
