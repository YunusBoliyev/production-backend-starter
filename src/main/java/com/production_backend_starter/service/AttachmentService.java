package com.production_backend_starter.service;

import com.production_backend_starter.config.properties.files.FileProperties;
import com.production_backend_starter.entity.Attachment;
import com.production_backend_starter.entity.User;
import com.production_backend_starter.entity.enums.FileType;
import com.production_backend_starter.handler.exeption.MultipartFileException;
import com.production_backend_starter.repository.AttachmentRepository;
import com.production_backend_starter.responseObject.AllApiResponse;
import com.production_backend_starter.service.mapper.AttachmentMapper;
import com.production_backend_starter.utill.MessageUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Year;
import java.util.Arrays;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AttachmentService {

    private final AttachmentRepository attachmentRepository;
    private final AttachmentMapper mapper;
    private final FileProperties fileProperties;
    private final MessageUtil messageUtil;

    @Transactional(rollbackFor = Exception.class)
    public Attachment saveFile(MultipartFile file, String folderName, FileType fileType) throws IOException {
        // === Fayl haqida asosiy ma'lumotlar ===
        String originalName = file.getOriginalFilename();
        String contentType = file.getContentType();
        long size = file.getSize();

        String extension = "";
        if (originalName != null && originalName.contains(".")) {
            extension = originalName.substring(originalName.lastIndexOf('.') + 1);
        }

        // === 1. Bosqich: ID generatsiya qilinsin ===
        Attachment attachment = new Attachment();
        attachment.setOriginalName(originalName);
        attachment.setContentType(contentType);
        attachment.setSize(size);
        attachment.setFileType(fileType);

        // ID bu paytda Hibernate tomonidan generatsiya qilinadi
        attachment = attachmentRepository.saveAndFlush(attachment); // 👈 MUHIM! immediate flush

        // === 2. Faylni saqlash uchun yo‘llarni tayyorlash ===
        String currentYear = String.valueOf(Year.now().getValue());
        String relativePath = Paths.get(currentYear, folderName).toString();

        String basePath = fileProperties.getStore();
        if (!basePath.endsWith(File.separator)) {
            basePath += File.separator;
        }

        File folder = new File(basePath + relativePath);
        if (!folder.exists() && !folder.mkdirs()) {
            log.error("❌ Folder could not be created: {}", folder.getAbsolutePath());
            throw new IOException(messageUtil.getMessage("error.create.folder"));
        }

        // === 3. Faylni serverga yozish ===
        String storedName = attachment.getId() + (extension.isEmpty() ? "" : "." + extension);
        File destination = new File(folder, storedName);
        file.transferTo(destination.toPath());

        // === 4. Attachment ma’lumotlarini yangilash ===
        attachment.setName(storedName);
        attachment.setPathFile((relativePath + File.separator + storedName).replace("\\", "/"));

        // === 5. Yana save qilish ===
        return attachmentRepository.save(attachment);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteMultipleFiles(String... filePaths) {
        Arrays.stream(filePaths).forEach(filePath -> {
            Path normalizedPath = Paths.get(fileProperties.getStore() + filePath).normalize();
            File file = new File(String.valueOf(normalizedPath));
            file.delete();
        });
        attachmentRepository.deleteAllByPathFileIn(Arrays.asList(filePaths));
    }

    @Transactional(rollbackFor = Exception.class)
    public HttpEntity<?> uploadFile(MultipartFile file, FileType fileType, User user) {
        try {
            String directory = switch (fileType) {
                case AVATAR -> user.getId().toString() + "/" + fileType.getDirectoryPath();
                default -> fileType.getDirectoryPath();
            };
            Attachment attachment = saveFile(file, directory, fileType);
            return AllApiResponse.createResponse(messageUtil.getMessage("info.success.upload.file"), mapper.map2DTO(attachment));
        } catch (IOException e) {
            log.error("File upload failed for file type {}: error: {}", fileType, e.getMessage());
            throw new MultipartFileException("error.upload.file");
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public HttpEntity<?> delete(UUID id) {
        return attachmentRepository.findByIdAndDeletedFalse(id)
                .map(attachment -> {
                    deleteMultipleFiles(attachment.getPathFile());
                    return AllApiResponse.deleteResponse(messageUtil.getMessage("info.success.deleted"));
                })
                .orElseThrow();
    }
}
