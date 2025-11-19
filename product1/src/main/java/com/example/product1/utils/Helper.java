package com.example.product1.utils;

import com.example.product1.core.common.base.ResponseObject;
import org.springframework.http.ResponseEntity;

public class Helper {

    public static <T> ResponseEntity<ResponseObject<T>> createResponseEntity(ResponseObject<T> responseObject) {
        return new ResponseEntity<>(responseObject, responseObject.getStatus());
    }
}
