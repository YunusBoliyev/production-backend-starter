package com.production_backend_starter.controller.admin;

import com.production_backend_starter.service.PermissionService;
import com.production_backend_starter.service.filter.permission.PermissionFilter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/permission")
@RequiredArgsConstructor
@Slf4j
public class PermissionController {

    private final PermissionService service;

//    @PreAuthorize("hasAuthority('create.permission')")
//    @PostMapping
//    public HttpEntity<?> create(@RequestBody @Valid PermissionDto.PermissionCreationDto permissionDto) {
//        log.info("Create permission with code: {}", permissionDto.code());
//        return service.create(permissionDto);
//    }
//
//    @PreAuthorize("hasAuthority('update.permission')")
//    @PutMapping("/{id}")
//    public HttpEntity<?> update(@PathVariable(value = "id") Long id,
//                                @RequestBody @Valid PermissionDto.PermissionCreationDto permissionDto) {
//        log.info("Update permission by id: {}; with code: {}", id, permissionDto.code());
//        return service.update(id, permissionDto);
//    }

    @PreAuthorize("hasAuthority('get.by.id.permission')")
    @GetMapping("/{id}")
    public HttpEntity<?> getById(@PathVariable(value = "id") Long id) {
        log.info("Get permission by id: {}", id);
        return service.getById(id);
    }

    @PreAuthorize("hasAuthority('get.pageable.permission')")
    @GetMapping
    public HttpEntity<?> getAll(PermissionFilter filter) {
        log.info("Get all permissions by page: {}, size: {}, search by code: {}", filter.getPage(), filter.getSize(), filter.getCode());
        return service.getAll(filter);
    }

    @PreAuthorize("hasAuthority('get.all.permission')")
    @GetMapping("/all")
    public HttpEntity<?> getAll() {
        log.info("Get all permissions");
        return service.getAll();
    }

//    @PreAuthorize("hasAuthority('delete.permission')")
//    @DeleteMapping("/{id}")
//    public HttpEntity<?> delete(@PathVariable(value = "id") Long id) {
//        log.info("Delete permission by id: {}", id);
//        return service.delete(id);
//    }
}
