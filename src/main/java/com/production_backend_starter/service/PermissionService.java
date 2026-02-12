package com.production_backend_starter.service;

import com.production_backend_starter.entity.Permission;
import com.production_backend_starter.handler.exeption.ConflictException;
import com.production_backend_starter.handler.exeption.NotFoundException;
import com.production_backend_starter.payload.admin.request.PermissionDto;
import com.production_backend_starter.repository.PermissionRepository;
import com.production_backend_starter.responseObject.AllApiResponse;
import com.production_backend_starter.service.filter.permission.PermissionFilter;
import com.production_backend_starter.service.mapper.PermissionMapper;
import com.production_backend_starter.utill.MessageUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PermissionService {

    private final PermissionRepository permissionRepository;
    private final PermissionMapper mapper;
    private final MessageUtil messageUtil;

    @Transactional(rollbackFor = Exception.class)
    public HttpEntity<?> create(PermissionDto.PermissionCreationDto permissionDto) {
        if (permissionRepository.findByCodeAndDeletedFalse(permissionDto.code()).isPresent()) {
            log.error("Permission already exists by code: {}", permissionDto.code());
            throw new ConflictException(messageUtil.getMessage("warning.exist.already.permission", permissionDto.code()), 409001);
        }
        return AllApiResponse.createResponse(messageUtil.getMessage("info.success.created"),
                mapper.map2DTO(
                        permissionRepository.save(
                                mapper.map2Entity(permissionDto)
                        )));
    }

    @Transactional(rollbackFor = Exception.class)
    public HttpEntity<?> update(Long id, PermissionDto.PermissionCreationDto permissionDto) {
        Permission permission = permissionRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> {
                    log.error("Permission not found by id: {}", id);
                    return new NotFoundException(messageUtil.getMessage("warning.not.found.by.id", id), 404001);
                });
        if (permissionRepository.findByCodeNotId(permissionDto.code(), id).isPresent()) {
            log.error("Permission already exists by code: {}", permissionDto.code());
            throw new ConflictException(messageUtil.getMessage("warning.exist.already.permission", permissionDto.code()), 409001);
        }
        permission.setCode(permissionDto.code());
        permission.setName(permissionDto.name());
        return AllApiResponse.successResponse(messageUtil.getMessage("info.success.updated"),
                mapper.map2DTO(
                        permissionRepository.save(
                                permission
                        )));
    }

    public HttpEntity<?> getById(Long id) {
        return AllApiResponse.successResponse(messageUtil.getMessage("info.success"),
                mapper.map2DTO(
                        permissionRepository.findByIdAndDeletedFalse(id)
                                .orElseThrow(() -> {
                                    log.error("Permission not found by id: {}", id);
                                    return new NotFoundException(messageUtil.getMessage("warning.not.found.by.id", id), 404001);
                                })
                ));
    }

    public HttpEntity<?> getAll(PermissionFilter filter) {
        return AllApiResponse.successResponse(messageUtil.getMessage("info.success"),
                permissionRepository.findAllByFilter(filter.getCode(), filter.pageable()),
                filter.getPage(), filter.getSize()
        );
    }

    public HttpEntity<?> getAll() {
        return AllApiResponse.successResponse(messageUtil.getMessage("info.success"),
                permissionRepository.findAllNative()
        );
    }

    @Transactional(rollbackFor = Exception.class)
    public HttpEntity<?> delete(Long id) {
        permissionRepository.findByIdAndDeletedFalse(id)
                .ifPresentOrElse(permission -> {
                            permission.setDeleted(true);
                            permissionRepository.save(permission);
                        },
                        () -> {
                            log.error("Permission not found by id: {}", id);
                            throw new NotFoundException(messageUtil.getMessage("warning.not.found.by.id", id), 404001);
                        });
        return AllApiResponse.deleteResponse(messageUtil.getMessage("info.success.deleted"));
    }
}
