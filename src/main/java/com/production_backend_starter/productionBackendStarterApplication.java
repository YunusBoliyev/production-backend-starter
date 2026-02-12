package com.production_backend_starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.TimeZone;

@SpringBootApplication
@EnableJpaRepositories
@EnableCaching
@EnableScheduling
public class productionBackendStarterApplication {

    public static void main(String[] args) {
//        Proyekt uchun kerak bolgan vaqt zonani o'rnatish
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Tashkent"));

        SpringApplication.run(productionBackendStarterApplication.class, args);
    }

}
