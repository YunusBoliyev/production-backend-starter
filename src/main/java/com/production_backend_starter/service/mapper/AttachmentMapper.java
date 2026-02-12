package com.production_backend_starter.service.mapper;

import com.production_backend_starter.entity.Attachment;
import com.production_backend_starter.payload.AttachmentDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class AttachmentMapper implements EntityMapper<Attachment, AttachmentDto>{
}
