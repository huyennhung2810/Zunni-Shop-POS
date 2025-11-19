package com.example.product1.core.KhachHang.dto.Response;

import com.example.product1.core.KhachHang.dto.LichSuGiaoDichDTO;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class KhachHangDetailResponse extends KhachHangResponse{
    private Long tongSoDon;
    private BigDecimal tongChiTieu;

    // Lịch sử giao dịch chi tiết
    private List<LichSuGiaoDichDTO> lichSuGiaoDich;
}
