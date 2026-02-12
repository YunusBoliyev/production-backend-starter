package com.production_backend_starter.repository;

import com.production_backend_starter.entity.Role;
import com.production_backend_starter.payload.admin.response.RoleProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByIdAndDeletedFalse(Long id);

    Optional<Role> findByCodeAndDeletedFalse(String code);

    @Query(value = """
            select *
            from as_roles t
            where t.deleted = false
              and t.code = :code
              and (:id is null or t.id != :id)""", nativeQuery = true)
    Optional<Role> findByCodeNotId(@Param("code") String code,
                                   @Param("id") Long id);

    @Query(value = """
            select t.id                                           as id,
                   t.created_by                                   as createdBy,
                   to_char(t.created_at, 'DD.MM.YYYY HH24:MI:SS') as createdAt,
                   t.updated_by                                   as updatedBy,
                   to_char(t.updated_at, 'DD.MM.YYYY HH24:MI:SS') as updateAt,
                   t.code                                         as code,
                   t.name                                         as name,
                   json_agg(
                           json_build_object(
                                   'id', p.id,
                                   'createdBy', p.created_by,
                                   'createdAt', to_char(p.created_at, 'DD.MM.YYYY HH24:MI:SS'),
                                   'updatedBy', p.updated_by,
                                   'updateAt', to_char(p.updated_at, 'DD.MM.YYYY HH24:MI:SS'),
                                   'code', p.code,
                                   'name', p.name
                           ) order by p.code
                   )                                              as permissions
            from roles t
                     left join role_permissions rp on rp.role_id = t.id
                     left join permissions p on p.id = rp.permission_id and p.deleted = false
            where t.deleted = false
              and (:code is null or t.code ilike :code)
            group by t.id, t.created_by, t.created_at, t.updated_by, t.updated_at, t.code, t.name
            order by t.created_at desc""", nativeQuery = true)
    Page<RoleProjection> findAllByFilter(@Param("code") String code,
                                         Pageable pageable);

    @Query(value = """
            select t.id   as id,
                   t.code as code,
                   t.name as name
            from roles t
            where t.deleted = false
            order by t.code""", nativeQuery = true)
    List<RoleProjection.SelectProjection> findAllNative();
}
