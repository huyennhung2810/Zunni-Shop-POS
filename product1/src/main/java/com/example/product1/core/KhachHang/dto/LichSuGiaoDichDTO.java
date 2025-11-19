package com.example.product1.core.KhachHang.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class LichSuGiaoDichDTO {
    private String maHoaDon;
    private Long ngayTao;
    private BigDecimal tongTienHang; // Tổng tiền trước giảm giá
    private BigDecimal tongThanhToan; // Tổng tiền Khách hàng thực trả (đã áp dụng giảm giá)
    private String trangThaiHoaDon;
    private String tenNhanVien;
}
