package com.production_backend_starter.service.mapper;

import com.production_backend_starter.entity.Permission;
import com.production_backend_starter.entity.Role;
import com.production_backend_starter.handler.exeption.BadRequestException;
import com.production_backend_starter.payload.admin.request.RoleDto;
import com.production_backend_starter.repository.PermissionRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring",
        uses = {PermissionMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class RoleMapper implements EntityMapper<Role, RoleDto> {

    @Autowired
    private PermissionRepository permissionRepository;

    @Mapping(target = "permissions", source = "permissionIds", qualifiedByName = "mapPermissionIdsToPermissions")
    public abstract Role map2Entity(RoleDto.RoleCreationDto roleCreationDto);

    @Named("mapPermissionIdsToPermissions")
    public Set<Permission> mapPermissionIdsToPermissions(Set<Long> permissionIds) {
        return permissionIds.stream()
                .map(permissionId -> permissionRepository.findByIdAndDeletedFalse(permissionId).
                        orElseThrow(() -> new BadRequestException("Permission id " + permissionId + " not found", 400002)))
                .collect(Collectors.toSet());
    }
}
