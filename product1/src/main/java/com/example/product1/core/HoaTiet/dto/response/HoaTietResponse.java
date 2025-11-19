package com.example.product1.core.HoaTiet.dto.response;

import lombok.Data;

@Data
public class HoaTietResponse {
    private String id;
    private String maHoaTiet;
    private String tenHoaTiet;
    private String trangThai;
    private Long createdDate;
}
