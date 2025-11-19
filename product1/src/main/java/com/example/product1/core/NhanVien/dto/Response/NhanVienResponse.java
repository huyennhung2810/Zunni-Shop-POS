package com.example.product1.core.NhanVien.dto.Response;

import com.example.product1.entity.ChucVu;
import lombok.Data;

import java.time.LocalDate;

@Data
public class NhanVienResponse {
    private String id;
    private String maNhanVien;
    private String tenNhanVien;
    private LocalDate ngaySinh;
    private Boolean gioiTinh;
    private String diaChi;
    private String email;
    private String soDienThoai;

    // Trường thay thế cho idChucVu, chứa TÊN chức vụ
    private String idChucVu;
    private String tenChucVu;

    private String tenDangNhap;
    private String trangThai;
    private Long createdDate;
}
