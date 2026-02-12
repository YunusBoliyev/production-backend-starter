package com.production_backend_starter.controller;

import com.production_backend_starter.service.DistrictService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.context.i18n.LocaleContextHolder.getLocale;

@RestController
@RequestMapping("/district")
@RequiredArgsConstructor
@Slf4j
public class DistrictController {

    private final DistrictService districtService;

    @GetMapping("/select")
    public HttpEntity<?> getOptions(@RequestParam(name = "region_id", required = false) Long regionId) {
        String lang = getLocale().getLanguage();
        log.info("Get options for district: {}", regionId);
        return districtService.getOptions(regionId, lang);
    }
}
