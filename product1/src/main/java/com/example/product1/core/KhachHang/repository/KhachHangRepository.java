package com.example.product1.core.KhachHang.repository;

import com.example.product1.entity.KhachHang;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface KhachHangRepository extends JpaRepository<KhachHang, String> {

    Optional<KhachHang> findBySoDienThoai(String soDienThoai);

    @Query("""
        SELECT kh FROM KhachHang kh
        WHERE (:keyword IS NULL OR :keyword = '') OR (
            LOWER(kh.tenKhachHang) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(kh.maKhachHang) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            kh.soDienThoai LIKE CONCAT('%', :keyword, '%')
        )
        ORDER BY kh.maKhachHang DESC
    """)
    List<KhachHang> searchKhachHang(@Param("keyword") String keyword);
}
