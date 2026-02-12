package com.production_backend_starter.config.properties.files;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "application.file")
public class FileProperties {

    private String store;
}
