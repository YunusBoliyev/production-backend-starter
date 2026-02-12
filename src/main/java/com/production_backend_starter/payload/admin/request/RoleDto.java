package com.production_backend_starter.payload.admin.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.production_backend_starter.utill.AppConstants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.Set;

public record RoleDto(Long id,
                      Long createdBy,
                      @JsonFormat(pattern = AppConstants.DEFAULT_TIME_FORMAT)
                      LocalDateTime createdAt,
                      Long updatedBy,
                      @JsonFormat(pattern = AppConstants.DEFAULT_TIME_FORMAT)
                      LocalDateTime updatedAt,
                      String code,
                      String name,
                      Set<PermissionDto> permissions) {

    public record RoleCreationDto(@NotBlank String code,
                                  @NotBlank String name,
                                  @NotNull Set<Long> permissionIds) {
    }
}
