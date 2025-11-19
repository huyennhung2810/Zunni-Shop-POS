package com.example.product1.core.HoaTiet.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class HoaTietRequest {
    @NotBlank(message = "Mã họa tiết không được để trống")
    @Size(max = 10)
    private String maHoaTiet;

    @NotBlank(message = "Tên họa tiết không được để trống")
    @Size(max = 50)
    private String tenHoaTiet;

    // Trạng thái được gửi dưới dạng số (0 hoặc 1)
    private Short trangThai;
}
