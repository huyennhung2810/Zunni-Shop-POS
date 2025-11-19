package com.example.product1.core.MauSac.service;

import com.example.product1.core.MauSac.dto.request.MauSacRequest;
import com.example.product1.core.MauSac.dto.response.MauSacResponse;
import com.example.product1.core.common.base.ResponseObject;

import java.util.List;

public interface MauSacService {
    ResponseObject<MauSacResponse> add(MauSacRequest r);
    ResponseObject<MauSacResponse> update (String id,MauSacRequest r);
    ResponseObject<MauSacResponse> delete (String id);
    ResponseObject<List<MauSacResponse>> getAll();
    ResponseObject<MauSacResponse> getById(String id);
    ResponseObject<List<MauSacResponse>> search(String keyword);
}
