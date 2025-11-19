package com.example.product1.core.KieuDang.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class KieuDangRequest {
    @NotBlank(message = "Mã kiểu dáng không được để trống")
    @Size(max = 10)
    private String maKieuDang;

    @NotBlank(message = "Tên kiểu dáng không được để trống")
    @Size(max = 50)
    private String tenKieuDang;

    private Short trangThai;
}
