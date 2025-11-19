package com.example.product1.repository;

import com.example.product1.entity.MauSac;
import com.example.product1.entity.MauSac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface MauSacRepository extends JpaRepository<MauSac, String> {
    Optional<MauSac> findByMaMauSac(String maMauSac);
    @Query("""
        SELECT ms FROM MauSac ms
        WHERE (:keyword IS NULL OR :keyword = '') OR (
            LOWER(ms.maMauSac) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(ms.tenMauSac) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
        ORDER BY ms.maMauSac DESC
    """)
    List<MauSac> searchMauSac(@Param("keyword") String keyword);
}
