package com.example.product1.repository;

import com.example.product1.entity.HoaDon;
import com.example.product1.entity.KieuDang;
import com.example.product1.entity.MauSac;
import com.example.product1.entity.SanPham;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface SanPhamRepository extends JpaRepository<SanPham, String> {
    Optional<SanPham> findByMaSanPham(String maSanPham);
    @Query("""
        SELECT sp FROM SanPham sp
        WHERE (:keyword IS NULL OR :keyword = '') OR (
            LOWER(sp.maSanPham) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(sp.tenSanPham) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
        ORDER BY sp.maSanPham DESC
    """)
    List<SanPham> searchSanPham(@Param("keyword") String keyword);
}
