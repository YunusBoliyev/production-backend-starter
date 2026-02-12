package com.production_backend_starter.controller.admin;

import com.production_backend_starter.payload.admin.request.RoleDto;
import com.production_backend_starter.service.RoleService;
import com.production_backend_starter.service.filter.role.RoleFilter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/role")
@RequiredArgsConstructor
@Slf4j
public class RoleController {

    private final RoleService service;

    @PreAuthorize("hasAuthority('create.role')")
    @PostMapping
    public HttpEntity<?> create(@RequestBody @Valid RoleDto.RoleCreationDto roleDto) {
        log.info("Create role with code: {}", roleDto.code());
        return service.create(roleDto);
    }

    @PreAuthorize("hasAuthority('update.role')")
    @PutMapping("/{id}")
    public HttpEntity<?> update(@PathVariable(value = "id") Long id,
                                @RequestBody @Valid RoleDto.RoleCreationDto roleDto) {
        log.info("Update role by id: {}; with code: {}", id, roleDto.code());
        return service.update(id, roleDto);
    }

    @PreAuthorize("hasAuthority('get.by.id.role')")
    @GetMapping("/{id}")
    public HttpEntity<?> getById(@PathVariable(value = "id") Long id) {
        log.info("Get role by id: {}", id);
        return service.getById(id);
    }

    @PreAuthorize("hasAuthority('get.pageable.role')")
    @GetMapping
    public HttpEntity<?> getAllByPageable(RoleFilter filter) {
        log.info("Get all roles by page: {}, size: {}, search by code: {}", filter.getPage(), filter.getSize(), filter.getCode());
        return service.getAllByPageable(filter);
    }

    @PreAuthorize("hasAuthority('get.all.role')")
    @GetMapping("/all")
    public HttpEntity<?> getAll() {
        log.info("Get all roles");
        return service.getAll();
    }

    @PreAuthorize("hasAuthority('delete.role')")
    @DeleteMapping("/{id}")
    public HttpEntity<?> delete(@PathVariable(value = "id") Long id) {
        log.info("Delete role by id: {}", id);
        return service.delete(id);
    }
}
