package com.example.product1.core.PhieuGiamGia.service;

import com.example.product1.core.PhieuGiamGia.dto.request.PhieuGiamGiaRequest;
import com.example.product1.core.PhieuGiamGia.dto.response.PhieuGiamGiaResponse;
import com.example.product1.core.common.base.ResponseObject;

import java.util.List;

public interface PhieuGiamGiaService {
    ResponseObject<List<PhieuGiamGiaResponse>> getALl();
    ResponseObject<PhieuGiamGiaResponse> add (PhieuGiamGiaRequest r);
    ResponseObject<PhieuGiamGiaResponse> remove (String id);
    ResponseObject<PhieuGiamGiaResponse> update (String id, PhieuGiamGiaRequest r);
    ResponseObject<List<PhieuGiamGiaResponse>> search (String keyword);
    ResponseObject<PhieuGiamGiaResponse> getById (String id);
}
