package com.example.product1.repository;

import com.example.product1.entity.KieuDang;
import com.example.product1.entity.KieuDang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface KieuDangRepository extends JpaRepository<KieuDang, String> {
    Optional<KieuDang> findByMaKieuDang(String maKieuDang);
    @Query("""
        SELECT kd FROM KieuDang kd
        WHERE (:keyword IS NULL OR :keyword = '') OR (
            LOWER(kd.maKieuDang) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(kd.tenKieuDang) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
        ORDER BY kd.maKieuDang DESC
    """)
    List<KieuDang> searchKieuDang(@Param("keyword") String keyword);
}
