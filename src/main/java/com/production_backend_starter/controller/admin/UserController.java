package com.production_backend_starter.controller.admin;

import com.production_backend_starter.payload.admin.request.UserDto;
import com.production_backend_starter.service.UserService;
import com.production_backend_starter.service.filter.user.UserFilter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService service;

    @PreAuthorize("hasAuthority('create.user')")
    @PostMapping
    public HttpEntity<?> create(@RequestBody @Valid UserDto.CreatetionDto userDto) {
        log.info("Create user");
        return service.create(userDto);
    }

    @PreAuthorize("hasAuthority('update.user')")
    @PutMapping("/{id}")
    public HttpEntity<?> update(@PathVariable Long id,
                                @RequestBody @Valid UserDto.CreatetionDto userDto) {
        log.info("Update user with id: {}", id);
        return service.update(id, userDto);
    }

    @PreAuthorize("hasAuthority('get.by.id.user')")
    @GetMapping("/{id}")
    public HttpEntity<?> getById(@PathVariable Long id) {
        log.info("Get user by id: {}", id);
        return service.getById(id);
    }

    @PreAuthorize("hasAuthority('get.pageable.user')")
    @GetMapping
    public HttpEntity<?> getAll(UserFilter filter) {
        log.info("Get all users by page: {}, size: {}, search: {}, userType: {}",
                filter.getPage(), filter.getSize(), filter.getSearchKey(), filter.getUserType());
        return service.getAll(filter);
    }

    @PreAuthorize("hasAuthority('delete.user')")
    @DeleteMapping("/{id}")
    public HttpEntity<?> delete(@PathVariable Long id) {
        log.info("Delete user with id: {}", id);
        return service.delete(id);
    }
}
