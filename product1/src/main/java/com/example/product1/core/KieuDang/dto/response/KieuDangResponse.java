package com.example.product1.core.KieuDang.dto.response;

import lombok.Data;

@Data
public class KieuDangResponse {
    private String id;
    private String maKieuDang;
    private String tenKieuDang;
    private String trangThai;
    private Long createdDate;
}
