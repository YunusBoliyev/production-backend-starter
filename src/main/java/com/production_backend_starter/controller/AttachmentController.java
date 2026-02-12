package com.production_backend_starter.controller;

import com.production_backend_starter.annotation.CurrentUser;
import com.production_backend_starter.entity.User;
import com.production_backend_starter.entity.enums.FileType;
import com.production_backend_starter.service.AttachmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
@RequestMapping("/attachment")
@RequiredArgsConstructor
@Slf4j
public class AttachmentController {

    private final AttachmentService attachmentService;

    @PreAuthorize("hasAuthority('upload.file')")
    @PostMapping(value = "/upload", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public HttpEntity<?> uploadFile(@RequestParam("file") MultipartFile file,
                                    @RequestParam("fileType") FileType fileType,
                                    @CurrentUser User user) {
        log.info("File upload request received for file type: {}", fileType);
        return attachmentService.uploadFile(file, fileType, user);
    }

    @PreAuthorize("hasAuthority('delete.file')")
    @DeleteMapping("/{id}")
    public HttpEntity<?> deleteFile(@PathVariable UUID id) {
        log.info("Delete file request received for id: {}", id);
        return attachmentService.delete(id);
    }
}
