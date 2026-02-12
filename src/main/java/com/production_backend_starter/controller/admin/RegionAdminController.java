package com.production_backend_starter.controller.admin;

import com.production_backend_starter.payload.admin.request.RegionDto;
import com.production_backend_starter.service.RegionService;
import com.production_backend_starter.service.filter.region.RegionFilter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import static org.springframework.context.i18n.LocaleContextHolder.getLocale;

@RestController
@RequestMapping("/admin/region")
@RequiredArgsConstructor
@Slf4j
public class RegionAdminController {

    private final RegionService service;

    @PreAuthorize("hasAuthority('create.region')")
    @PostMapping("/create")
    public HttpEntity<?> create(@RequestBody @Valid RegionDto.RegionCreationDto regionDto) {
        log.info("Create new Region: {}", regionDto.toString());
        return service.creatRegion(regionDto);
    }

    @PreAuthorize("hasAuthority('update.region')")
    @PutMapping("/{id}")
    public HttpEntity<?> update(@PathVariable("id") Long regionId,
                                @RequestBody @Valid RegionDto.RegionCreationDto regionDto) {
        log.info("Update region by id: {}", regionId);
        return service.updateRegion(regionId, regionDto);
    }

    @PreAuthorize("hasAuthority('delete.region')")
    @DeleteMapping("/{id}")
    public HttpEntity<?> delete(@PathVariable("id") Long regionId) {
        log.info("Delete region by id: {}", regionId);
        return service.delete(regionId);
    }

    @PreAuthorize("hasAuthority('get.pageable.region')")
    @GetMapping()
    public HttpEntity<?> getAll(RegionFilter filter) {
        log.info("Get region pageable. Filter: {}", filter.toString());
        return service.getAll(filter, getLocale().getLanguage());
    }
}
