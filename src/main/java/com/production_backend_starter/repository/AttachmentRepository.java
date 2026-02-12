package com.production_backend_starter.repository;


import com.production_backend_starter.entity.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface AttachmentRepository extends JpaRepository<Attachment, UUID> {

    Optional<Attachment> findByIdAndDeletedFalse(UUID id);

    void deleteAllByPathFileIn(Collection<String> pathFile);
}
