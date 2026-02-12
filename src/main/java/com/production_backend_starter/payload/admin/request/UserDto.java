package com.production_backend_starter.payload.admin.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.production_backend_starter.entity.enums.GenderEnum;
import com.production_backend_starter.entity.enums.UserType;
import com.production_backend_starter.utill.AppConstants;
import jakarta.validation.constraints.NotNull;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

public record UserDto(Long id,
                      Long createdBy,
                      @JsonFormat(pattern = AppConstants.DEFAULT_TIME_FORMAT)
                      LocalDateTime createdAt,
                      Long updatedBy,
                      @JsonFormat(pattern = AppConstants.DEFAULT_TIME_FORMAT)
                      LocalDateTime updatedAt,
                      String username,
                      String fullName,
                      Date birthDate,
                      GenderEnum gender,
                      Set<RoleDto> roles,
                      Set<PermissionDto> permissions,
                      Set<PermissionDto> allPermissions,
                      UserType userType) {

    public record CreatetionDto(
            @NotNull String username,
            @NotNull String fullName,
            @NotNull String password,
            @JsonFormat(pattern = "yyyy-MM-dd")
            LocalDate birthDate,
            GenderEnum gender,
            Set<Long> roleIds,
            Set<Long> permissionIds,
            UserType userType) {
    }
}
