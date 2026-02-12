package com.production_backend_starter.service.mapper;

import com.production_backend_starter.entity.District;
import com.production_backend_starter.entity.Region;
import com.production_backend_starter.payload.admin.request.DistrictDto;
import com.production_backend_starter.repository.RegionRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class DistrictMapper implements EntityMapper<District, DistrictDto> {

    @Autowired
    private RegionRepository regionRepository;

    @Mapping(target = "region", source = "regionId", qualifiedByName = "mapRegionIdToRegion")
    public abstract District map2Entity(DistrictDto.DistrictCreationDto dto);

    @Named("mapRegionIdToRegion")
    public Region mapRegionIdToRegion(Long regionId) {
        return regionRepository.findByIdAndDeletedFalse(regionId).orElse(null);
    }
}
