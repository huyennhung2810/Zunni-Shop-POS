package com.example.product1.core.SanPham.controller;

import com.example.product1.core.SanPham.dto.request.SanPhamRequest;
import com.example.product1.core.SanPham.service.SanPhamService;
import com.example.product1.infrastructure.constant.MappingConstants;
import com.example.product1.utils.Helper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(MappingConstants.API_ADMIN_SANPHAM)
public class SanPhamController {
    private final SanPhamService sanPhamService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return Helper.createResponseEntity(sanPhamService.getALl());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable String id){
        return Helper.createResponseEntity(sanPhamService.getById(id));
    }

    @PostMapping
    public ResponseEntity<?> create( @Valid @RequestBody SanPhamRequest request) {
        return Helper.createResponseEntity(sanPhamService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody SanPhamRequest request) {
        return Helper.createResponseEntity(sanPhamService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        return Helper.createResponseEntity(sanPhamService.delete(id));
    }

    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam(required = false) String keyword) {
        return Helper.createResponseEntity(sanPhamService.search(keyword));
    }
}
