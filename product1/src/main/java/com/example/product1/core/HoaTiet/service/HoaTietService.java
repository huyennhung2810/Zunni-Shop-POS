package com.example.product1.core.HoaTiet.service;

import com.example.product1.core.HoaTiet.dto.request.HoaTietRequest;
import com.example.product1.core.HoaTiet.dto.response.HoaTietResponse;
import com.example.product1.core.common.base.ResponseObject;

import java.util.List;

public interface HoaTietService {
    ResponseObject<HoaTietResponse> create(HoaTietRequest request);
    ResponseObject<HoaTietResponse> update(String id, HoaTietRequest request);
    ResponseObject<HoaTietResponse> delete(String id);
    ResponseObject<HoaTietResponse> getById(String id);
    ResponseObject<List<HoaTietResponse>> getAll();
    ResponseObject<List<HoaTietResponse>> search(String keyword);
}
