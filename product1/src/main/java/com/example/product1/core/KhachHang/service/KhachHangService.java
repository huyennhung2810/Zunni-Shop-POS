package com.example.product1.core.KhachHang.service;

import com.example.product1.core.KhachHang.dto.Request.KhachHangRequest;
import com.example.product1.core.KhachHang.dto.Response.KhachHangDetailResponse;
import com.example.product1.core.KhachHang.dto.Response.KhachHangResponse;
import com.example.product1.core.common.base.ResponseObject;

import java.util.List;

public interface KhachHangService {
    ResponseObject<KhachHangResponse> create(KhachHangRequest request);
    ResponseObject<KhachHangResponse> update(String id, KhachHangRequest request);
    ResponseObject<KhachHangResponse> delete(String id);
    ResponseObject<KhachHangResponse> getById(String id);
    ResponseObject<List<KhachHangResponse>> getAll();
    ResponseObject<List<KhachHangResponse>> search(String keyword);
    ResponseObject<KhachHangDetailResponse> getDetailWithHistory(String id);
}
