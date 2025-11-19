package com.example.product1.core.ChatLieuVai.service;

import com.example.product1.core.ChatLieuVai.dto.request.ChatLieuVaiRequest;
import com.example.product1.core.ChatLieuVai.dto.response.ChatLieuVaiResponse;
import com.example.product1.core.common.base.ResponseObject;

import java.util.List;

public interface ChatLieuVaiService {
    ResponseObject<ChatLieuVaiResponse> add(ChatLieuVaiRequest r);
    ResponseObject<ChatLieuVaiResponse> update(String id,ChatLieuVaiRequest r);
    ResponseObject<ChatLieuVaiResponse> delete(String id);
    ResponseObject<ChatLieuVaiResponse> getById(String id);
    ResponseObject<List<ChatLieuVaiResponse>> getAll();
    ResponseObject<List<ChatLieuVaiResponse>> search(String keyword);
}
