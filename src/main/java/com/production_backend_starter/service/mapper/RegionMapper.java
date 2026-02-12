package com.production_backend_starter.service.mapper;

import com.production_backend_starter.entity.Region;
import com.production_backend_starter.payload.admin.request.RegionDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
unmappedTargetPolicy =   ReportingPolicy.IGNORE)
public abstract class RegionMapper implements EntityMapper<Region, RegionDto> {

    public abstract Region map2Entity(RegionDto.RegionCreationDto dto);
}
