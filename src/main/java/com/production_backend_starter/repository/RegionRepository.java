package com.production_backend_starter.repository;


import com.production_backend_starter.entity.Region;
import com.production_backend_starter.payload.OptionProjection;
import com.production_backend_starter.payload.admin.response.RegionProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface RegionRepository extends JpaRepository<Region, Long> {

    Optional<Region> findByIdAndDeletedFalse(Long id);

    @Modifying
    @Query(value = """
            update regions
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
                       end)                                       as name
            from regions t
            where t.deleted = false
              and (:search is null or (
                t.name_uz ilike concat('%', :search, '%')
                    or t.name_ru ilike concat('%', :search, '%')
                    or t.name_en ilike concat('%', :search, '%')))
              and (:from is null or t.created_at >= cast(:from as timestamp))
              and (:to is null or t.created_at <= cast(:to as timestamp))
            order by t.created_at desc""", nativeQuery = true)
    Page<RegionProjection> getAllForAdminNative(@Param("search") String search,
                                                @Param("from") String from,
                                                @Param("to") String to,
                                                @Param("lang") String lang,
                                                Pageable pageable);

    @Query(value = """
            select r.id     as id,
                   (case
                        when :lang = 'en' then r.name_en
                        when :lang = 'ru' then r.name_ru
                        else name_uz
                       end) as name
            from regions r
            where r.deleted = false
            order by (case
                          when :lang = 'en' then r.name_en
                          when :lang = 'ru' then r.name_ru
                          else name_uz
                end)""", nativeQuery = true)
    List<OptionProjection> getOptions(@Param("lang") String lang);
}
