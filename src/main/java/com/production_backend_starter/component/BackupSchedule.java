package com.production_backend_starter.component;

import com.production_backend_starter.config.properties.backup.BackupPostgresProperties;
import com.production_backend_starter.config.properties.files.FileProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class BackupSchedule {

    private final BackupPostgresProperties postgresProperties;
    private final FileProperties fileProperties;

    @Value("${spring.datasource.username}")
    private String pgUsername;
    @Value("${spring.datasource.password}")
    private String pgPassword;


    @Scheduled(cron = "0 0 1 * * *")
    public void backupDb() {
        if (postgresProperties.isOn()) {
            try {
                DateFormat timeFormat = new SimpleDateFormat("dd-MM-yyyy HH-mm-ss");
                Timestamp currentTime = new Timestamp(System.currentTimeMillis());
                String dumpFile = fileProperties.getStore() + postgresProperties.getFolderName() + postgresProperties.getDatabaseName() + " " + timeFormat.format(currentTime) + ".sql"; // Specify your desired backup file path

                File folder = new File(fileProperties.getStore() + postgresProperties.getFolderName());
                if (!folder.exists() && folder.mkdirs()) {
                    System.out.println("Backup folder created!");
                }

//                File create
//                File path = new File(dumpFile);
//                if (!path.exists()) {
//                    path.createNewFile();
//                System.out.println("Backup file created!");
//                }

                List<String> baseCmds = new ArrayList<>();
                baseCmds.add(postgresProperties.getPathPgDump());
                baseCmds.add("-h");
                baseCmds.add("localhost"); // Specify your database host
                baseCmds.add("-U");
                baseCmds.add(pgUsername); // Specify your database username
                baseCmds.add("-b");
                baseCmds.add("-v");
                baseCmds.add("-f");
                baseCmds.add(dumpFile);
                baseCmds.add(postgresProperties.getDatabaseName());

                ProcessBuilder pb = new ProcessBuilder(baseCmds);

                // Set the password (optional)
                Map<String, String> env = pb.environment();
                env.put("PGPASSWORD", pgPassword); // Replace with your actual database password


                Process process = pb.start();
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
                String line;
                while ((line = reader.readLine()) != null) {
                    log.warn(line);
                }
                reader.close();

                int exitCode = process.waitFor();
                if (exitCode == 0) {
                    log.info("Backup created successfully!");
                } else {
                    log.error("Failed to create backup!");
                }
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
