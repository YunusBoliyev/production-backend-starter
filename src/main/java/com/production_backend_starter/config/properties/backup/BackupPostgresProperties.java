package com.production_backend_starter.config.properties.backup;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "application.backup.postgres")
public class BackupPostgresProperties {

    private boolean on;
    private String pathPgDump;
    private String databaseName;
    private String folderName;
}
