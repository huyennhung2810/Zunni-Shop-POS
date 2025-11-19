package com.example.product1.core.KichThuoc.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class KichThuocRequest {

    @NotBlank(message = "Mã kích thước không được để trống")
    @Size(max = 10)
    private String maKichThuoc;

    @NotBlank(message = "Tên kích thước không được để trống")
    @Size(max = 50)
    private String tenKichThuoc;

    private Short trangThai;
}
