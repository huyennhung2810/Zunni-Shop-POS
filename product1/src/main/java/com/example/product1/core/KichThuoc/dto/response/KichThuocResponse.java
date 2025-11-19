package com.example.product1.core.KichThuoc.dto.response;

import lombok.Data;

@Data
public class KichThuocResponse {
    private String id;
    private String maKichThuoc;
    private String tenKichThuoc;
    private String trangThai;
    private Long createdDate;
}
