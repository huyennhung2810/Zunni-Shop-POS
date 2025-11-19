package com.example.product1.core.SanPham.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class SanPhamChiTietRequest {
    @NotBlank(message = "Mã chi tiết sản phẩm không được để trống")
    @Size(max = 100, message = "Mã không được vượt quá 100 ký tự")
    private String maSanPhamChiTiet;

    @NotNull(message = "Giá nhập không được để trống")
    @Positive(message = "Giá nhập phải là số dương")
    private BigDecimal giaNhap;

    @NotNull(message = "Số lượng không được để trống")
    @PositiveOrZero(message = "Số lượng phải lớn hơn hoặc bằng 0")
    private Integer soLuong;

    @NotNull(message = "Đơn giá không được để trống")
    @Positive(message = "Đơn giá phải là số dương")
    private BigDecimal donGia;

    /**
     * Trạng thái: 1 = Hoạt động, 0 = Không hoạt động
     * Thường khi tạo mới, service sẽ tự gán là 1.
     * Khi cập nhật, client có thể gửi trạng thái mới.
     */
    private Short trangThai;
    private Long createdDate;

    @NotBlank(message = "ID Sản phẩm không được để trống")
    private String idSanPham;

    @NotBlank(message = "ID Màu sắc không được để trống")
    private String idMauSac;

    @NotBlank(message = "ID Kích thước không được để trống")
    private String idKichThuoc;

    @NotBlank(message = "ID Chất liệu không được để trống")
    private String idChatLieu;

    @NotBlank(message = "ID Kiểu dáng không được để trống")
    private String idKieuDang;

    @NotBlank(message = "ID Họa tiết không được để trống")
    private String idHoaTiet;
}
