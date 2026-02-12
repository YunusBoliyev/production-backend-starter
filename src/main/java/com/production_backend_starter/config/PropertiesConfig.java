package com.production_backend_starter.config;

import com.production_backend_starter.config.properties.ApplicationProperties;
import com.production_backend_starter.config.properties.backup.BackupPostgresProperties;
import com.production_backend_starter.config.properties.files.FileProperties;
import com.production_backend_starter.config.properties.jwt.JWTProperties;
import com.production_backend_starter.config.properties.swagger.SwaggerProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({
        ApplicationProperties.class,
        SwaggerProperties.class,
        JWTProperties.class,
        BackupPostgresProperties.class,
        FileProperties.class
})
public class PropertiesConfig {

}
