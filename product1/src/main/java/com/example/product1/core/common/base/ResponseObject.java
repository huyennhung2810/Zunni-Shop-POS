package com.example.product1.core.common.base;

import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponseObject <T> {

    private String message;
    private HttpStatus status;
    private T data;

    public static <T> ResponseObject<T> success(String message, T data) {
        return ResponseObject.<T>builder()
                .message(message)
                .status(HttpStatus.OK)
                .data(data)
                .build();
    }

    public static <T> ResponseObject<T> error(String message, HttpStatus status) {
        return ResponseObject.<T>builder()
                .message(message)
                .status(status)
                .data(null)
                .build();
    }
}
