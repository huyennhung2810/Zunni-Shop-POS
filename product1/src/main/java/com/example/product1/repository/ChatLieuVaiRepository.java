package com.example.product1.repository;

import com.example.product1.entity.ChatLieuVai;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChatLieuVaiRepository extends JpaRepository<ChatLieuVai, String> {
    Optional<ChatLieuVai> findByMaChatLieu(String maChatLieu);
    @Query("""
        SELECT clv FROM ChatLieuVai clv
        WHERE (:keyword IS NULL OR :keyword = '') OR (
            LOWER(clv.maChatLieu) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(clv.tenChatLieu) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
        ORDER BY clv.maChatLieu DESC
    """)
    List<ChatLieuVai> searchChatLieu(@Param("keyword") String keyword);
}
