package com.production_backend_starter.config.properties.swagger;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "application.swagger")
public class SwaggerProperties {

    private String username;
    private String password;
}
