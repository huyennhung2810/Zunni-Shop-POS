package com.example.product1.core.ChatLieuVai.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ChatLieuVaiRequest {

    @NotBlank(message = "Mã chất liệu không được để trống")
    @Size(max = 10)
    private String maChatLieu;

    @NotBlank(message = "Tên chất liệu không được để trống")
    @Size(max = 50)
    private String tenChatLieu;

    private Short trangThai;
}
