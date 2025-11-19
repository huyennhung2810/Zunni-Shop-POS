package com.example.product1.core.NhanVien.dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class NhanVienRequest {
    @Size(max = 10)
    private String maNhanVien;

    @Size(max = 30)
    @NotBlank(message = "Tên nhân viên không được để trống")
    private String tenNhanVien;

    private LocalDate ngaySinh;

    private Boolean gioiTinh;

    @Size(max = 100)
    private String diaChi;

    @Size(max = 100)
    @Email
    private String email;

    @Size(max = 15)
    private String soDienThoai;

    // Trường này nhận ID của Chức vụ từ người dùng
    @NotNull
    private String idChucVu;

    @Size(max = 30)
    @NotNull
    private String tenDangNhap;

    @Size(max = 255)
    private String matKhau;

    private Short trangThai;
}
