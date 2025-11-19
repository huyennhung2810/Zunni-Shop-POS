package com.example.product1.core.MauSac.dto.response;

import lombok.Data;

@Data
public class MauSacResponse {
    private String id;
    private String maMauSac;
    private String tenMauSac;
    private String trangThai;
    private Long createdDate;
}
