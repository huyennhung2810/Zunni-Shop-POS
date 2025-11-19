package com.example.product1.core.SanPham.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SanPhamRequest {
    @NotBlank(message = "Mã sản phẩm không được để trống")
    private String maSanPham;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String tenSanPham;

    private Short trangThai;
    private Long createdDate;
}
