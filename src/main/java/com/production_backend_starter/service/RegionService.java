package com.production_backend_starter.service;

import com.production_backend_starter.entity.Region;
import com.production_backend_starter.handler.exeption.NotFoundException;
import com.production_backend_starter.payload.admin.request.RegionDto;
import com.production_backend_starter.repository.RegionRepository;
import com.production_backend_starter.responseObject.AllApiResponse;
import com.production_backend_starter.service.filter.region.RegionFilter;
import com.production_backend_starter.service.mapper.RegionMapper;
import com.production_backend_starter.utill.DateTimeUtil;
import com.production_backend_starter.utill.MessageUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RegionService {

    private final RegionRepository regionRepository;
    private final RegionMapper mapper;
    private final MessageUtil messageUtil;

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = "region_select", allEntries = true)
    public HttpEntity<?> creatRegion(RegionDto.RegionCreationDto regionDto) {
        Region region = mapper.map2Entity(regionDto);
        regionRepository.save(region);
        return AllApiResponse.createResponse(messageUtil.getMessage("info.success.created"),
                mapper.map2DTO(region));
    }

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = "region_select", allEntries = true)
    public HttpEntity<?> updateRegion(Long regionId, RegionDto.RegionCreationDto regionDto) {
        regionRepository.findByIdAndDeletedFalse(regionId)
                .orElseThrow(() -> new NotFoundException(messageUtil.getMessage("warning.not.found.by.id", regionId), 404001));
        Region region = mapper.map2Entity(regionDto);
        region.setId(regionId);
        regionRepository.save(region);
        return AllApiResponse.successResponse(messageUtil.getMessage("info.success"),
                mapper.map2DTO(region));
    }

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = "region_select", allEntries = true)
    public HttpEntity<?> delete(Long regionId) {
        return regionRepository.findByIdAndDeletedFalse(regionId)
                .map(region -> {
                    regionRepository.updateDeletedTrueByIdNative(regionId);
                    return AllApiResponse.deleteResponse(messageUtil.getMessage("info.success.deleted"));
                })
                .orElseThrow(() -> new NotFoundException(messageUtil.getMessage("warning.not.found.by.id", regionId), 404001));
    }

    public HttpEntity<?> getAll(RegionFilter filter, String language) {
        return AllApiResponse.successResponse(messageUtil.getMessage("info.success"),
                regionRepository.getAllForAdminNative(
                        filter.getSearch(),
                        DateTimeUtil.formatLocalDateTimeToString(filter.getFrom()),
                        DateTimeUtil.formatLocalDateTimeToString(filter.getTo()),
                        language,
                        filter.pageable()),
                filter.getPage(),
                filter.getSize());
    }

    @Cacheable(cacheNames = "region_select", key = "#lang")
    public HttpEntity<?> getOptions(String lang) {
        return AllApiResponse.successResponse(
                messageUtil.getMessage("info.success"), regionRepository.getOptions(lang));
    }
}
