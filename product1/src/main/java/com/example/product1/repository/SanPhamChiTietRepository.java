package com.example.product1.repository;

import com.example.product1.entity.SanPhamChiTiet;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface SanPhamChiTietRepository extends JpaRepository<SanPhamChiTiet, String> {
    Optional<SanPhamChiTiet> findByMaSanPhamChiTiet(String maSanPhamChiTiet);
    @Query("""
        SELECT spct FROM SanPhamChiTiet spct
        WHERE (:keyword IS NULL OR :keyword = '') OR (
            LOWER(spct.maSanPhamChiTiet) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(spct.tenSanPham) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
        ORDER BY spct.maSanPhamChiTiet DESC
    """)
    List<SanPhamChiTiet> searchSanPhamChiTiet(@Param("keyword") String keyword);

    Optional<SanPhamChiTiet> findByIdSanPhamIdAndIdMauSacIdAndIdKichThuocIdAndIdChatLieuIdAndIdKieuDangIdAndIdHoaTietId(@NotBlank(message = "ID Sản phẩm không được để trống") String idSanPham, @NotBlank(message = "ID Màu sắc không được để trống") String idMauSac, @NotBlank(message = "ID Kích thước không được để trống") String idKichThuoc, @NotBlank(message = "ID Chất liệu không được để trống") String idChatLieu, @NotBlank(message = "ID Kiểu dáng không được để trống") String idKieuDang, @NotBlank(message = "ID Họa tiết không được để trống") String idHoaTiet);
}
