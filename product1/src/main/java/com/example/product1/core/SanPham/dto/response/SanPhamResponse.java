package com.example.product1.core.SanPham.dto.response;

import lombok.Data;

@Data
public class SanPhamResponse {
    private String id;
    private String maSanPham;
    private String tenSanPham;
    private String trangThai;
    private Long createdDate;
}
