package com.production_backend_starter.payload;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.production_backend_starter.utill.AppConstants;

import java.time.LocalDateTime;
import java.util.UUID;

public record AttachmentDto(UUID id,
                            Long createdBy,
                            @JsonFormat(pattern = AppConstants.DEFAULT_TIME_FORMAT)
                            LocalDateTime createdAt,
                            Long updatedBy,
                            @JsonFormat(pattern = AppConstants.DEFAULT_TIME_FORMAT)
                            LocalDateTime updatedAt,
                            String name,
                            String originalName,
                            String fileType,
                            String pathFile,
                            String contentType,
                            double size) {
}
