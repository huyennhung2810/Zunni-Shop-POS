package com.example.product1.repository;

import com.example.product1.entity.HoaTiet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface HoaTietRepository extends JpaRepository<HoaTiet, String> {
    Optional<HoaTiet> findByMaHoaTiet(String maHoaTiet);
    @Query("""
        SELECT ht FROM HoaTiet ht
        WHERE (:keyword IS NULL OR :keyword = '') OR (
            LOWER(ht.maHoaTiet) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(ht.tenHoaTiet) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
        ORDER BY ht.maHoaTiet DESC
    """)
    List<HoaTiet> searchHoaTiet(@Param("keyword") String keyword);
}
