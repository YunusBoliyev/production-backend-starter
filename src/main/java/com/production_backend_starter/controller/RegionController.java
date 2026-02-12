package com.production_backend_starter.controller;

import com.production_backend_starter.service.RegionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.context.i18n.LocaleContextHolder.getLocale;

@RestController
@RequestMapping("/region")
@RequiredArgsConstructor
@Slf4j
public class RegionController {

    private final RegionService regionService;

    @GetMapping("/select")
    public HttpEntity<?> getOptions() {
        String lang = getLocale().getLanguage();
        log.info("Get options for region");
        return regionService.getOptions(lang);
    }
}
