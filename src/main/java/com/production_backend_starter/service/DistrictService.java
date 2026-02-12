package com.production_backend_starter.service;

import com.production_backend_starter.entity.District;
import com.production_backend_starter.handler.exeption.NotFoundException;
import com.production_backend_starter.payload.admin.request.DistrictDto;
import com.production_backend_starter.repository.DistrictRepository;
import com.production_backend_starter.responseObject.AllApiResponse;
import com.production_backend_starter.service.filter.district.DistrictFilter;
import com.production_backend_starter.service.mapper.DistrictMapper;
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
public class DistrictService {

    private final DistrictRepository districtRepository;
    private final DistrictMapper mapper;
    private final MessageUtil messageUtil;

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = "district_select", allEntries = true)
    public HttpEntity<?> create(DistrictDto.DistrictCreationDto districtDto) {
        District district = mapper.map2Entity(districtDto);
        districtRepository.save(district);
        return AllApiResponse.createResponse(messageUtil.getMessage("info.success.created"), mapper.map2DTO(district));
    }

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = "district_select", allEntries = true)
    public HttpEntity<?> update(Long districtId, DistrictDto.DistrictCreationDto districtDto) {
        districtRepository.findByIdAndDeletedFalse(districtId)
                .orElseThrow(() -> new NotFoundException(messageUtil.getMessage("warning.not.found.by.id", districtId), 404001));
        District district = mapper.map2Entity(districtDto);
        district.setId(districtId);
        districtRepository.save(district);
        return AllApiResponse.successResponse(messageUtil.getMessage("info.success.updated"), mapper.map2DTO(district));
    }

    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(value = "district_select", allEntries = true)
    public HttpEntity<?> delete(Long districtId) {
        return districtRepository.findByIdAndDeletedFalse(districtId)
                .map(district -> {
                    districtRepository.updateDeletedTrueByIdNative(districtId);
                    return AllApiResponse.deleteResponse(messageUtil.getMessage("info.success.deleted"));
                })
                .orElseThrow(() -> new NotFoundException(messageUtil.getMessage("warning.not.found.by.id", districtId), 404001));
    }

    public HttpEntity<?> getAll(DistrictFilter filter, String language) {
        return AllApiResponse.successResponse(
                messageUtil.getMessage("info.success"),
                districtRepository.getAllForAdminNative(
                        filter.getSearch(),
                        DateTimeUtil.formatLocalDateTimeToString(filter.getFrom()),
                        DateTimeUtil.formatLocalDateTimeToString(filter.getTo()),
                        filter.getRegionId(),
                        language,
                        filter.pageable()
                ),
                filter.getPage(),
                filter.getSize()
        );
    }

    @Cacheable(
            cacheNames = "district_select",
            key = "T(String).valueOf(#regionId != null ? #regionId : 'all').concat('_').concat(T(String).valueOf(#language))"
    )
    public HttpEntity<?> getOptions(Long regionId, String language) {
        return AllApiResponse.successResponse(
                messageUtil.getMessage("info.success"), districtRepository.getOptionsNative(regionId, language));
    }
}
