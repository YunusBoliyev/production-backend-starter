package com.production_backend_starter.repository;

import com.production_backend_starter.entity.District;
import com.production_backend_starter.payload.OptionProjection;
import com.production_backend_starter.payload.admin.response.DistrictProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DistrictRepository extends JpaRepository<District, Long> {

    Optional<District> findByIdAndDeletedFalse(Long id);

    @Modifying
    @Query(value = """
            update districts
            set deleted = true
            where id = :id""", nativeQuery = true)
    void updateDeletedTrueByIdNative(@Param("id") Long id);

    @Query(value = """
            select t.id                                           as id,
                   t.created_by                                   as createdBy,
                   to_char(t.created_at, 'DD.MM.YYYY HH24:MI:SS') as createdAt,
                   t.updated_by                                   as updatedBy,
                   to_char(t.updated_at, 'DD.MM.YYYY HH24:MI:SS') as updatedAt,
                   (case
                        when :lang = 'en' then t.name_en
                        when :lang = 'ru' then t.name_ru
                        else t.name_uz
                       end)                                       as name,
                   json_build_object('id', r.id,
                                     'createdBy', r.created_by,
                                     'createdAt', to_char(r.created_at, 'DD.MM.YYYY HH24:MI:SS'),
                                     'updatedBy', r.updated_by,
                                     'updatedAt', to_char(r.updated_at, 'DD.MM.YYYY HH24:MI:SS'),
                                     'name', (case
                                                  when :lang = 'en' then r.name_en
                                                  when :lang = 'ru' then r.name_ru
                                                  else r.name_uz
                       end))                                      as region
            from districts t
                     left join regions r on r.id = t.region_id
            where t.deleted = false
              and (:search is null or (
                t.name_uz ilike concat('%', :search, '%')
                    or t.name_ru ilike concat('%', :search, '%')
                    or t.name_en ilike concat('%', :search, '%')))
              and (:from is null or t.created_at >= cast(:from as timestamp))
              and (:to is null or t.created_at <= cast(:to as timestamp))
              and (:region_id is null or r.id = :region_id)
            order by t.created_at desc""", nativeQuery = true)
    Page<DistrictProjection> getAllForAdminNative(@Param("search") String search,
                                                  @Param("from") String from,
                                                  @Param("to") String to,
                                                  @Param("region_id") Long regionId,
                                                  @Param("lang") String lang,
                                                  Pageable pageable);

    @Query(value = """
            select t.id     as id,
                   (case
                        when :lang = 'en' then t.name_en
                        when :lang = 'ru' then t.name_ru
                        else t.name_uz
                       end) as name
            from districts t
                     left join regions r on r.id = t.region_id
            where t.deleted = false
              and (:region_id is null or r.id = :region_id)
            order by (case
                          when :lang = 'en' then r.name_en
                          when :lang = 'ru' then r.name_ru
                          else r.name_uz
                end),
                     (case
                          when :lang = 'en' then t.name_en
                          when :lang = 'ru' then t.name_ru
                          else t.name_uz
                         end)""", nativeQuery = true)
    List<OptionProjection> getOptionsNative(@Param("region_id") Long regionId,
                                            @Param("lang") String lang);
}
