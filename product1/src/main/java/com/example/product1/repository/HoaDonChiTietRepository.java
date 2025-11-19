package com.example.product1.repository;

import com.example.product1.entity.HoaDonChiTiet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
@Repository
public interface HoaDonChiTietRepository extends JpaRepository<HoaDonChiTiet, String> {
    // Sửa JPQL: Dùng 'ct.idHoaDon.id' thay vì 'ct.hoaDon.id'
    @Query("SELECT SUM(ct.soLuong * ct.donGia) FROM HoaDonChiTiet ct WHERE ct.idHoaDon.id = :hoaDonId")
    BigDecimal calculateTongTienHangByHoaDonId(@Param("hoaDonId") String hoaDonId);
}
