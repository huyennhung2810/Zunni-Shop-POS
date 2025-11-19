package com.example.product1.infrastructure.constant;

public class MappingConstants {

//    API Version prefix
    public static final String API_VERSION_PREFIX = "/api/v1";

    //Constants representing the base paths for various resources
    public static final String ADMIN = "/admin";

    //Constants representing the full paths for various resources
    public static final String API_ADMIN_PREFIX = API_VERSION_PREFIX + ADMIN;

    // Constants representing the full paths for various resources under admin
    public static final String API_ADMIN_CHATLIEUVAI = API_ADMIN_PREFIX + "/chatLieuVai";
    public static final String API_ADMIN_CHUCVU = API_ADMIN_PREFIX + "/chucVu";
    public static final String API_ADMIN_DOTGIAMGIA = API_ADMIN_PREFIX + "/dotGiamGia";
    public static final String API_ADMIN_DOTGIAMGIACHITIET = API_ADMIN_PREFIX + "/dotGiamGiaChitiet";
    public static final String API_ADMIN_HINHTHUCTHANHTOAN = API_ADMIN_PREFIX + "/hinhThucThanhToan";
    public static final String API_ADMIN_HOADON = API_ADMIN_PREFIX + "/hoaDon";
    public static final String API_ADMIN_HOADONCHITIET = API_ADMIN_PREFIX + "/hoaDonChitiet";
    public static final String API_ADMIN_HOATIET = API_ADMIN_PREFIX + "/hoaTiet";
    public static final String API_ADMIN_KHACHHANG = API_ADMIN_PREFIX + "/khachHang";
    public static final String API_ADMIN_KICHTHUOC = API_ADMIN_PREFIX + "/kichThuoc";
    public static final String API_ADMIN_KIEUDANG = API_ADMIN_PREFIX + "/kieuDang";
    public static final String API_ADMIN_MAUSAC = API_ADMIN_PREFIX + "/mauSac";
    public static final String API_ADMIN_NHANVIEN = API_ADMIN_PREFIX + "/nhanVien";
    public static final String API_ADMIN_PHIEUGIAMGIA = API_ADMIN_PREFIX + "/phieuGiamGia";
    public static final String API_ADMIN_PHIEUGIAMGIAKHACHHANG = API_ADMIN_PREFIX + "/phieuGiamGiaKhachHang";
    public static final String API_ADMIN_SANPHAM = API_ADMIN_PREFIX + "/sanPham";
    public static final String API_ADMIN_SANPHAMCHITIET = API_ADMIN_PREFIX + "/sanPhamChiTiet";

    private MappingConstants() {
        throw new IllegalStateException("Utility class");
    }
}
