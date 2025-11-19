package com.example.product1.core.SanPham.service;

import com.example.product1.core.SanPham.dto.request.SanPhamRequest;
import com.example.product1.core.SanPham.dto.response.SanPhamResponse;
import com.example.product1.core.common.base.ResponseObject;
import org.springframework.stereotype.Service;

import java.util.List;

public interface SanPhamService {
    ResponseObject<List<SanPhamResponse>> getALl();
    ResponseObject<SanPhamResponse> create(SanPhamRequest request);
    ResponseObject<SanPhamResponse> update(String id, SanPhamRequest request);
    ResponseObject<SanPhamResponse> delete(String id);
    ResponseObject<SanPhamResponse> getById(String id);
    ResponseObject<List<SanPhamResponse>> search(String keyword);
}
