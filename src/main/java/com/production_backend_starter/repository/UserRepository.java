package com.production_backend_starter.repository;

import com.production_backend_starter.entity.User;
import com.production_backend_starter.payload.admin.response.UserProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsernameAndDeletedFalse(String username);

    Optional<User> findByIdAndDeletedFalse(Long id);

    Optional<User> findByUsernameAndDeletedFalseAndEnabledTrue(String username);

    @Query(value = """
            select *
            from as_auth_user t
            where t.deleted = false
              and (:username is null or t.username = :username)
              and (:id is null or t.id != :id)""", nativeQuery = true)
    Optional<User> findByUsernameNotId(@Param("username") String username,
                                       @Param("id") Long id);

    @Query(value = """
            select *
            from as_auth_user t
            where t.deleted = false
              and (:hemis_id is null or t.hemis_id = :hemis_id)
              and (:id is null or t.id != :id)""", nativeQuery = true)
    Optional<User> findByHemisIdNotId(@Param("hemis_id") String hemisId,
                                      @Param("id") Long id);

    @Query(value = """
            select t.id                                                        as id,
                   t.created_by                                                as createdBy,
                   to_char(t.created_at, 'DD.MM.YYYY HH24:MI:SS')              as createdAt,
                   t.updated_by                                                as updatedBy,
                   to_char(t.updated_at, 'DD.MM.YYYY HH24:MI:SS')              as updateAt,
                   t.username                                                  as username,
                   t.full_name                                                 as fullName,
                   to_char(t.birth_date, 'DD.MM.YYYY')                         as birthDate,
                   t.gender                                                    as gender,
            
                   -- roles
                   coalesce((select json_agg(json_build_object(
                                                     'id', r.id,
                                                     'createdBy', r.created_by,
                                                     'createdAt', to_char(r.created_at, 'DD.MM.YYYY HH24:MI:SS'),
                                                     'updatedBy', r.updated_by,
                                                     'updateAt', to_char(r.updated_by, 'DD.MM.YYYY HH24:MI:SS'),
                                                     'code', r.code,
                                                     'name', r.name
                                             ) order by r.code)
                             from auth_users_roles ur
                                      join roles r on r.id = ur.roles_id and r.deleted = false
                             where ur.auth_users_id = t.id), '[]')             as roles,
            
                   -- only user permissions
                   coalesce((select json_agg(json_build_object(
                           'id', p.id,
                           'createdBy', p.created_by,
                           'createdAt', to_char(p.created_at, 'DD.MM.YYYY HH24:MI:SS'),
                           'updatedBy', p.updated_by,
                           'updateAt', to_char(p.updated_at, 'DD.MM.YYYY HH24:MI:SS'),
                           'code', p.code,
                           'name', p.name
                                             ))
                             from auth_users_permissions up
                                      join permissions p on p.id = up.permissions_id and p.deleted = false
                             where up.auth_users_id = t.id), '[]')             as permissions,
            
                   -- all permissions (user + role)
                   coalesce((select json_agg(distinct jsonb_build_object(
                           'id', perm.id,
                           'createdBy', perm.created_by,
                           'createdAt', to_char(perm.created_at, 'DD.MM.YYYY HH24:MI:SS'),
                           'updatedBy', perm.updated_by,
                           'updateAt', to_char(perm.updated_at, 'DD.MM.YYYY HH24:MI:SS'),
                           'code', perm.code,
                           'name', perm.name
                                                      ))
                             from (select p.*
                                   from auth_users_permissions up
                                            join permissions p on p.id = up.permissions_id and p.deleted = false
                                   where up.auth_users_id = t.id
                                   union
                                   select p2.*
                                   from auth_users_roles ur
                                            join role_permissions rp on rp.role_id = ur.roles_id
                                            join permissions p2 on p2.id = rp.permission_id and p2.deleted = false
                                   where ur.auth_users_id = t.id) perm), '[]') as allPermissions
            
            from auth_users t
            where t.deleted = false
              and ((:search is null or t.username ilike concat('%', :search, '%'))
                or (:search is null or t.full_name ilike concat('%', :search, '%')))
              and (:user_type is null or t.user_type = :user_type)
            order by t.created_at desc""",
            countQuery = """
                    select count(1)
                    from auth_users t
                    where t.deleted = false
                      and ((:search is null or t.username ilike concat('%', :search, '%'))
                        or (:search is null or t.full_name ilike concat('%', :search, '%')))
                      and (:user_type is null or t.user_type = :user_type)""", nativeQuery = true)
    Page<UserProjection> findAllByFilter(@Param("search") String search,
                                         @Param("user_type") String userType,
                                         Pageable pageable);
}
