package com.example.product1.core.KhachHang.dto.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class KhachHangRequest {

    @Size(max = 20)
    private String maKhachHang;


    @Size(max = 50)
    @NotBlank(message = "Tên khách hàng không được để trống")
    private String tenKhachHang;

    @Size(max = 15)
    @NotBlank(message = "Số điện thoại không được để trống")
    private String soDienThoai;

    @Size(max = 100)
    private String email;

    private Boolean gioiTinh; // true: Nam, false: Nữ (hoặc dùng String)
    private Short trangThai; // 0: Không hoạt động, 1: Hoạt động (dùng kiểu tinyint/Short)

}
