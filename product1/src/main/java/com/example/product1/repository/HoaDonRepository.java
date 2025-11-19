package com.example.product1.repository;

import com.example.product1.entity.HoaDon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface HoaDonRepository extends JpaRepository<HoaDon, String> {
    List<HoaDon> findByIdKhachHang_IdOrderByCreatedDateDesc(String id);
}
