package com.production_backend_starter.controller.admin;

import com.production_backend_starter.payload.admin.request.DistrictDto;
import com.production_backend_starter.service.DistrictService;
import com.production_backend_starter.service.filter.district.DistrictFilter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import static org.springframework.context.i18n.LocaleContextHolder.getLocale;

@RestController
@RequestMapping("/admin/district")
@RequiredArgsConstructor
@Slf4j
public class DistrictAdminController {

    private final DistrictService districtService;

    @PreAuthorize("hasAuthority('create.district')")
    @PostMapping("/create")
    public HttpEntity<?> create(@RequestBody @Valid DistrictDto.DistrictCreationDto districtDto) {
        log.info("Create new District: {}", districtDto.toString());
        return districtService.create(districtDto);
    }

    @PreAuthorize("hasAuthority('update.district')")
    @PutMapping("/{id}")
    public HttpEntity<?> update(@PathVariable("id") Long districtId,
                                @RequestBody @Valid DistrictDto.DistrictCreationDto districtDto) {
        log.info("Update district by id: {}", districtId);
        return districtService.update(districtId, districtDto);
    }

    @PreAuthorize("hasAuthority('delete.district')")
    @DeleteMapping("/{id}")
    public HttpEntity<?> delete(@PathVariable("id") Long districtId) {
        log.info("Delete district by id: {}", districtId);
        return districtService.delete(districtId);
    }

    @PreAuthorize("hasAuthority('get.pageable.district')")
    @GetMapping()
    public HttpEntity<?> getAll(DistrictFilter filter) {
        log.info("Get district pageable. Filter: {}", filter.toString());
        return districtService.getAll(filter, getLocale().getLanguage());
    }
}
