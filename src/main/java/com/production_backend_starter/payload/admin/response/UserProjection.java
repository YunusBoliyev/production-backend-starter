package com.production_backend_starter.payload.admin.response;

import com.fasterxml.jackson.annotation.JsonRawValue;

public interface UserProjection {
    Long getId();

    String getCreatedBy();

    String getCreatedAt();

    String getUpdatedBy();

    String getUpdateAt();

    String getUsername();

    String getFullName();

    String getBirthDate();

    String getGender();

    @JsonRawValue
    String getRoles();

    @JsonRawValue
    String getPermissions();

    @JsonRawValue
    String getAllPermissions();
}
