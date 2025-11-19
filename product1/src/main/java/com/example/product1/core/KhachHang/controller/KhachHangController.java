package com.example.product1.core.KhachHang.controller;

import com.example.product1.core.KhachHang.dto.Request.KhachHangRequest;
import com.example.product1.core.KhachHang.service.KhachHangService;
// Thay thế bằng MappingConstants thực tế của bạn
import com.example.product1.infrastructure.constant.MappingConstants;
// Thay thế bằng Helper utility class thực tế của bạn
import com.example.product1.utils.Helper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
// Đảm bảo MappingConstants.API_ADMIN_KHACHHANG được định nghĩa
@RequestMapping(MappingConstants.API_ADMIN_KHACHHANG)
@RequiredArgsConstructor
public class KhachHangController {

    private final KhachHangService khachHangService;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody KhachHangRequest request) {
        return Helper.createResponseEntity(khachHangService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody KhachHangRequest request) {
        // ID là String
        return Helper.createResponseEntity(khachHangService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        // ID là String
        return Helper.createResponseEntity(khachHangService.delete(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable String id) {
        // ID là String
        return Helper.createResponseEntity(khachHangService.getById(id));
    }

    @GetMapping
    public ResponseEntity<?> getAllCustomers() {
        return Helper.createResponseEntity(khachHangService.getAll());
    }

    // Phương thức search lấy từ KhachHangServiceImpl đã sửa
    @GetMapping("/search")
    public ResponseEntity<?> search(
            @RequestParam(required = false) String keyword
    ) {
        return Helper.createResponseEntity(khachHangService.search(keyword));
    }

    // Phương thức lấy chi tiết và lịch sử giao dịch
    @GetMapping("/{id}/history")
    public ResponseEntity<?> getDetailWithHistory(@PathVariable String id) {
        return Helper.createResponseEntity(khachHangService.getDetailWithHistory(id));
    }
}