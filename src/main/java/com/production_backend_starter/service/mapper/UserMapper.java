package com.production_backend_starter.service.mapper;

import com.production_backend_starter.entity.Permission;
import com.production_backend_starter.entity.Role;
import com.production_backend_starter.entity.User;
import com.production_backend_starter.handler.exeption.BadRequestException;
import com.production_backend_starter.payload.admin.request.PermissionDto;
import com.production_backend_starter.payload.admin.request.UserDto;
import com.production_backend_starter.repository.PermissionRepository;
import com.production_backend_starter.repository.RoleRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring",
        uses = {RoleMapper.class, PermissionMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class UserMapper implements EntityMapper<User, UserDto> {

    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private PermissionRepository permissionRepository;
    @Autowired
    private PermissionMapper permissionMapper;

    @Mapping(target = "roles", source = "roleIds", qualifiedByName = "mapRoleIdsToRoles")
    @Mapping(target = "permissions", source = "permissionIds", qualifiedByName = "mapUserPermissionIdsToPermissions")
    public abstract User map2Entity(UserDto.CreatetionDto createtionDto);

    @Named("mapRoleIdsToRoles")
    public Set<Role> mapRoleIdsToRoles(Set<Long> roleIds) {
        return roleIds.stream()
                .map(roleId -> roleRepository.findByIdAndDeletedFalse(roleId).
                        orElseThrow(() -> new BadRequestException("Role id " + roleId + " not found", 400001)))
                .collect(Collectors.toSet());
    }

    @Named("mapUserPermissionIdsToPermissions")
    public Set<Permission> mapUserPermissionIdsToPermissions(Set<Long> permissionIds) {
        return permissionIds.stream()
                .map(permissionId -> permissionRepository.findByIdAndDeletedFalse(permissionId).
                        orElseThrow(() -> new BadRequestException("Permission id " + permissionId + " not found", 400002)))
                .collect(Collectors.toSet());
    }

    @Override
    @Mapping(target = "allPermissions", source = ".", qualifiedByName = "mapAllPermissions")
    public abstract UserDto map2DTO(User user);

    @Named("mapAllPermissions")
    public Set<PermissionDto> mapAllPermissions(User user) {
        Set<PermissionDto> allPermissions = new HashSet<>();

        if (user.getAllPermissions() != null) {
            allPermissions.addAll(user.getAllPermissions().stream()
                    .map(permissionMapper::map2DTO)
                    .collect(Collectors.toSet()));
        }
        return allPermissions;
    }
}
