package com.example.product1.core.PhieuGiamGia.service.Impl;

import com.example.product1.core.PhieuGiamGia.dto.request.PhieuGiamGiaRequest;
import com.example.product1.core.PhieuGiamGia.dto.response.PhieuGiamGiaResponse;
import com.example.product1.core.PhieuGiamGia.service.PhieuGiamGiaService;
import com.example.product1.core.common.base.ResponseObject;
import com.example.product1.repository.PhieuGiamGiaKhachHangRepository;
import com.example.product1.repository.PhieuGiamGiaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class PhieuGiamGiaServiceImpl implements PhieuGiamGiaService {
    private final PhieuGiamGiaRepository pggRe;
    private final PhieuGiamGiaKhachHangRepository khRe;


    @Override
    public ResponseObject<List<PhieuGiamGiaResponse>> getALl() {
        return null;
    }

    @Override
    public ResponseObject<PhieuGiamGiaResponse> add(PhieuGiamGiaRequest r) {
        return null;
    }

    @Override
    public ResponseObject<PhieuGiamGiaResponse> remove(String id) {
        return null;
    }

    @Override
    public ResponseObject<PhieuGiamGiaResponse> update(String id, PhieuGiamGiaRequest r) {
        return null;
    }

    @Override
    public ResponseObject<List<PhieuGiamGiaResponse>> search(String keyword) {
        return null;
    }

    @Override
    public ResponseObject<PhieuGiamGiaResponse> getById(String id) {
        return null;
    }


}
