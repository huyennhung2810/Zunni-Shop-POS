package com.example.product1.core.PhieuGiamGia.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PhieuGiamGiaRequest {

        @NotBlank(message = "Mã phiếu giảm giá không được để trống")
        @Size(max = 10)
        private String maPhieuGiamGia;

        @NotBlank(message = "Tên phiếu giảm giá không được để trống")
        @Size(max = 30)
        private String tenPhieuGiamGia;

    private Short trangThai;
    private Long createdDate;


}
