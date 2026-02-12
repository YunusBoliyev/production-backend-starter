package com.production_backend_starter.payload.admin.response;

import com.fasterxml.jackson.annotation.JsonRawValue;

public interface RoleProjection {
    String getId();

    Long getCreatedBy();

    String getCreatedAt();

    Long getUpdatedBy();

    String getUpdateAt();

    String getCode();

    String getName();

    @JsonRawValue
    String getPermissions();

    public interface SelectProjection {
        String getId();

        String getCode();

        String getName();
    }
}
