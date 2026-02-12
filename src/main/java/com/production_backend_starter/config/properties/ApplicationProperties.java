package com.production_backend_starter.config.properties;

import com.production_backend_starter.config.properties.swagger.SwaggerProperties;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "application")
public class ApplicationProperties {

    private final SwaggerProperties swagger = new SwaggerProperties();
    private String url;
}
