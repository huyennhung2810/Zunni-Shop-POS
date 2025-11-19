package com.example.product1.core.SanPham.service;

import com.example.product1.core.SanPham.dto.request.SanPhamChiTietRequest;
import com.example.product1.core.SanPham.dto.request.SanPhamRequest;
import com.example.product1.core.SanPham.dto.response.SanPhamChiTietResponse;
import com.example.product1.core.SanPham.dto.response.SanPhamResponse;
import com.example.product1.core.common.base.ResponseObject;

import java.util.List;

public interface SanPhamChiTietService {
    ResponseObject<List<SanPhamChiTietResponse>> getALl();
    ResponseObject<SanPhamChiTietResponse> create(SanPhamChiTietRequest request);
    ResponseObject<SanPhamChiTietResponse> update(String id, SanPhamChiTietRequest request);
    ResponseObject<SanPhamChiTietResponse> delete(String id);
    ResponseObject<SanPhamChiTietResponse> getById(String id);
    ResponseObject<List<SanPhamChiTietResponse>> search(String keyword);
}
