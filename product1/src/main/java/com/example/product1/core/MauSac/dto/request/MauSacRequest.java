package com.example.product1.core.MauSac.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class MauSacRequest {
    @NotBlank(message = "Mã màu sắc không được để trống")
    @Size(max = 10)
    private String maMauSac;


    @NotBlank(message = "Tên màu sắc không được để trống")
    @Size(max = 50)
    private String tenMauSac;

    // Trạng thái được gửi dưới dạng số (0 hoặc 1)
    private Short trangThai;
}
