package com.example.product1.core.KichThuoc.service;

import com.example.product1.core.KichThuoc.dto.request.KichThuocRequest;
import com.example.product1.core.KichThuoc.dto.response.KichThuocResponse;
import com.example.product1.core.common.base.ResponseObject;

import java.util.List;

public interface KichThuocService {
    ResponseObject<List<KichThuocResponse>> getAll();
    ResponseObject<KichThuocResponse> getById(String id);
    ResponseObject<KichThuocResponse> add(KichThuocRequest r);
    ResponseObject<KichThuocResponse> update(String id,KichThuocRequest r);
    ResponseObject<KichThuocResponse> delete(String id);
    ResponseObject<List<KichThuocResponse>> search(String keyword);
}
