package com.production_backend_starter.entity;

import com.production_backend_starter.entity.base.AbsEntityUUID;
import com.production_backend_starter.entity.enums.FileType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "attachments")
public class Attachment extends AbsEntityUUID {

    private String name;

    private String originalName;

    @Enumerated(EnumType.STRING)
    private FileType fileType;

    private String pathFile;

    private String contentType;

    private double size;
}
