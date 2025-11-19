package com.example.product1.core.SanPham.dto.response;

import com.example.product1.entity.*;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class SanPhamChiTietResponse {
    // Thông tin của bản thân SanPhamChiTiet
    private String id;
    private String maSanPhamChiTiet;
    private BigDecimal giaNhap;
    private Integer soLuong;
    private BigDecimal donGia;
    private String trangThai;
    private Long createdDate;

    // --- Thông tin "flatten" từ các Entity liên quan ---

    // Thông tin từ SanPham
    private String idSanPham;
    private String tenSanPham;

    // Thông tin từ MauSac
    private String idMauSac;
    private String tenMauSac;

    // Thông tin từ KichThuoc
    private String idKichThuoc;
    private String tenKichThuoc;

    // Thông tin từ ChatLieuVai
    private String idChatLieu;
    private String tenChatLieu;

    // Thông tin từ KieuDang
    private String idKieuDang;
    private String tenKieuDang;

    // Thông tin từ HoaTiet
    private String idHoaTiet;
    private String tenHoaTiet;
}
