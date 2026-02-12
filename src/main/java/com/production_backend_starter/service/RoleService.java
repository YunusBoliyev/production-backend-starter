package com.production_backend_starter.service;

import com.production_backend_starter.entity.Role;
import com.production_backend_starter.handler.exeption.ConflictException;
import com.production_backend_starter.handler.exeption.NotFoundException;
import com.production_backend_starter.payload.admin.request.RoleDto;
import com.production_backend_starter.repository.RoleRepository;
import com.production_backend_starter.responseObject.AllApiResponse;
import com.production_backend_starter.service.filter.role.RoleFilter;
import com.production_backend_starter.service.mapper.RoleMapper;
import com.production_backend_starter.utill.MessageUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper mapper;
    private final MessageUtil messageUtil;

    @Transactional(rollbackFor = Exception.class)
    public HttpEntity<?> create(RoleDto.RoleCreationDto roleDto) {
        if (roleRepository.findByCodeAndDeletedFalse(roleDto.code()).isPresent()) {
            log.error("Role already exists by code: {}", roleDto.code());
            throw new ConflictException(messageUtil.getMessage("warning.exist.already.role", roleDto.code()), 409001);
        }
        return AllApiResponse.createResponse(messageUtil.getMessage("info.success.created"),
                mapper.map2DTO(
                        roleRepository.save(
                                mapper.map2Entity(roleDto)
                        )));
    }

    @Transactional(rollbackFor = Exception.class)
    public HttpEntity<?> update(Long id, RoleDto.RoleCreationDto roleDto) {
        Role role = roleRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> {
                    log.error("Role not found by id: {}", id);
                    return new NotFoundException(messageUtil.getMessage("warning.not.found.by.id", id), 404001);
                });
        if (roleRepository.findByCodeNotId(roleDto.code(), id).isPresent()) {
            log.error("Role already exists by code: {}", roleDto.code());
            throw new ConflictException(messageUtil.getMessage("warning.exist.already.role", roleDto.code()), 409001);
        }
        role.setCode(roleDto.code());
        role.setName(roleDto.name());
        role.setPermissions(mapper.mapPermissionIdsToPermissions(roleDto.permissionIds()));
        return AllApiResponse.successResponse(messageUtil.getMessage("info.success.updated"),
                mapper.map2DTO(
                        roleRepository.save(
                                role
                        )));
    }

    public HttpEntity<?> getById(Long id) {
        return AllApiResponse.successResponse(messageUtil.getMessage("info.success"),
                mapper.map2DTO(
                        roleRepository.findByIdAndDeletedFalse(id)
                                .orElseThrow(() -> {
                                    log.error("Role not found by id: {}", id);
                                    return new NotFoundException(messageUtil.getMessage("warning.not.found.by.id", id), 404001);
                                })
                ));
    }

    public HttpEntity<?> getAllByPageable(RoleFilter filter) {
        return AllApiResponse.successResponse(messageUtil.getMessage("info.success"),
                roleRepository.findAllByFilter(filter.getCode(), filter.pageable()),
                filter.getPage(), filter.getSize()
        );
    }

    public HttpEntity<?> getAll() {
        return AllApiResponse.successResponse(messageUtil.getMessage("info.success"),
                roleRepository.findAllNative()
        );
    }

    @Transactional(rollbackFor = Exception.class)
    public HttpEntity<?> delete(Long id) {
        roleRepository.findByIdAndDeletedFalse(id)
                .ifPresentOrElse(role -> {
                            role.setDeleted(true);
                            roleRepository.save(role);
                        },
                        () -> {
                            log.error("Role not found by id: {}", id);
                            throw new NotFoundException(messageUtil.getMessage("warning.not.found.by.id", id), 404001);
                        });
        return AllApiResponse.deleteResponse(messageUtil.getMessage("info.success.deleted"));
    }
}
