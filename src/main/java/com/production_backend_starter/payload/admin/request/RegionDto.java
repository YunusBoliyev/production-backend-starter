package com.production_backend_starter.payload.admin.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.production_backend_starter.utill.AppConstants;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record RegionDto(Long id,
                        Long createdBy,
                        @JsonFormat(pattern = AppConstants.DEFAULT_TIME_FORMAT)
                        LocalDateTime createdAt,
                        Long updatedBy,
                        @JsonFormat(pattern = AppConstants.DEFAULT_TIME_FORMAT)
                        LocalDateTime updatedAt,
                        String nameUz,
                        String nameRu,
                        String nameEn) {

    public record RegionCreationDto(@NotBlank String nameUz,
                                    @NotBlank String nameRu,
                                    @NotBlank String nameEn) {
    }
}
