package com.production_backend_starter.payload.admin.response;

public interface RegionProjection {

    Long getId();

    Long getCreatedBy();

    String getCreatedAt();

    Long getUpdatedBy();

    String getUpdatedAt();

    String getName();
}
