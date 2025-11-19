package com.example.product1.repository;

import com.example.product1.entity.HoaTiet;
import com.example.product1.entity.KichThuoc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface KichThuocRepository extends JpaRepository<KichThuoc, String> {
    Optional<KichThuoc> findByMaKichThuoc(String maKichThuoc);
    @Query("""
        SELECT kt FROM KichThuoc kt
        WHERE (:keyword IS NULL OR :keyword = '') OR (
            LOWER(kt.maKichThuoc) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(kt.tenKichThuoc) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
        ORDER BY kt.maKichThuoc DESC
    """)
    List<KichThuoc> searchKichThuoc(@Param("keyword") String keyword);
}
