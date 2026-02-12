package com.production_backend_starter.entity.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum FileType {
    BANNER("banners/"),
    AVATAR("avatars/");

    private final String directoryPath;
}
