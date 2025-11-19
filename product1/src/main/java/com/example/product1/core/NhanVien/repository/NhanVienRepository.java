package com.example.product1.core.NhanVien.repository;

import com.example.product1.entity.NhanVien;
import com.example.product1.entity.NhanVien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface NhanVienRepository extends JpaRepository<NhanVien, String> {
    Optional<NhanVien> findByTenDangNhap(String tenDangNhap);
    @Query("""
        SELECT nv FROM NhanVien nv
        WHERE (:keyword IS NULL OR :keyword = '') OR (
            LOWER(nv.maNhanVien) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(nv.tenNhanVien) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
        ORDER BY nv.maNhanVien DESC
    """)
    List<NhanVien> searchNhanVien(@Param("keyword") String keyword);
}
