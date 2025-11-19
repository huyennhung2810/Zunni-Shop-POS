package com.example.product1.core.NhanVien.service;

import com.example.product1.core.NhanVien.dto.Request.NhanVienRequest;
import com.example.product1.core.NhanVien.dto.Response.NhanVienResponse;
import com.example.product1.core.common.base.ResponseObject;

import java.util.List;

public interface NhanVienService {
    ResponseObject<NhanVienResponse> create(NhanVienRequest request);
    ResponseObject<NhanVienResponse> update(String id, NhanVienRequest request);
    ResponseObject<NhanVienResponse> delete(String id);
    ResponseObject<NhanVienResponse> getById(String id);
    ResponseObject<List<NhanVienResponse>> getAll();
    ResponseObject<List<NhanVienResponse>> search(String keyword);
}
