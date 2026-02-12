package com.production_backend_starter.payload.admin.response;

public interface PermissionProjection {
    String getId();

    Long getCreatedBy();

    String getCreatedAt();

    Long getUpdatedBy();

    String getUpdateAt();

    String getCode();

    String getName();

    public interface SelectProjection {
        String getId();

        String getCode();

        String getName();
    }
}
