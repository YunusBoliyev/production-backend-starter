package com.production_backend_starter.repository;

import com.production_backend_starter.entity.Permission;
import com.production_backend_starter.payload.admin.response.PermissionProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface PermissionRepository extends JpaRepository<Permission, UUID> {

    Optional<Permission> findByCode(String code);

    Set<Permission> findAllByDeletedFalse();

    Optional<Permission> findByIdAndDeletedFalse(Long id);

    Optional<Permission> findByCodeAndDeletedFalse(String code);

    @Query(value = """
            select *
            from permissions t
            where t.deleted = false
              and t.code = :code
              and (:id is null or t.id != :id)""", nativeQuery = true)
    Optional<Permission> findByCodeNotId(@Param("code") String code,
                                         @Param("id") Long id);

    @Query(value = """
            select t.id                                           as id,
                   t.created_by                                   as createdBy,
                   to_char(t.created_at, 'DD.MM.YYYY HH24:MI:SS') as createdAt,
                   t.updated_by                                   as updatedBy,
                   to_char(t.updated_at, 'DD.MM.YYYY HH24:MI:SS') as updateAt,
                   t.code                                         as code,
                   t.name                                         as name
            from permissions t
            where t.deleted = false
              and (:code is null or t.code ilike :code)
            order by t.created_at desc""", nativeQuery = true)
    Page<PermissionProjection> findAllByFilter(@Param("code") String code,
                                               Pageable pageable);

    @Query(value = """
            select t.id   as id,
                   t.code as code,
                   t.name as name
            from permissions t
            where t.deleted = false
            order by t.code""", nativeQuery = true)
    List<PermissionProjection.SelectProjection> findAllNative();
}
