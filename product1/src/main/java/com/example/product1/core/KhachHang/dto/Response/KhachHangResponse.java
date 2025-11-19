package com.example.product1.core.KhachHang.dto.Response;

import lombok.Data;

@Data
public class KhachHangResponse {
    private String id;
    private String maKhachHang;
    private String tenKhachHang;
    private String soDienThoai;
    private String email;
    private String gioiTinh; // Chuyển đổi từ Boolean sang String ("Nam"/"Nữ")
    private String trangThai; // Chuyển đổi từ Short sang String ("Hoạt động"/"Không hoạt động")
    private Long createdDate;
}
