package com.production_backend_starter.service.mapper;

import com.production_backend_starter.entity.Permission;
import com.production_backend_starter.payload.admin.request.PermissionDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class PermissionMapper implements EntityMapper<Permission, PermissionDto> {

    public abstract Permission map2Entity(PermissionDto.PermissionCreationDto permissionCreationDto);
}
