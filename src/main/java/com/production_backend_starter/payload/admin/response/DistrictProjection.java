package com.production_backend_starter.payload.admin.response;

import com.fasterxml.jackson.annotation.JsonRawValue;

public interface DistrictProjection {

    Long getId();

    Long getCreatedBy();

    String getCreatedAt();

    Long getUpdatedBy();

    String getUpdatedAt();

    String getName();

    @JsonRawValue
    String getRegion();
}
