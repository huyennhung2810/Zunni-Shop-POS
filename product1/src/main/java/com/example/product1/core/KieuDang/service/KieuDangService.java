package com.example.product1.core.KieuDang.service;

import com.example.product1.core.KieuDang.dto.request.KieuDangRequest;
import com.example.product1.core.KieuDang.dto.response.KieuDangResponse;
import com.example.product1.core.common.base.ResponseObject;

import java.util.List;

public interface KieuDangService {

    ResponseObject<List<KieuDangResponse>> getAll();
    ResponseObject<KieuDangResponse> getById(String id);
    ResponseObject<KieuDangResponse> add(KieuDangRequest r);
    ResponseObject<KieuDangResponse> update(String id, KieuDangRequest r);
    ResponseObject<KieuDangResponse> delete(String id);
    ResponseObject<List<KieuDangResponse>> search(String keyword);
}
