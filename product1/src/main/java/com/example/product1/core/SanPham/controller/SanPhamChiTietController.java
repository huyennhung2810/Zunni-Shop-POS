package com.example.product1.core.SanPham.controller;

import com.example.product1.core.SanPham.dto.request.SanPhamChiTietRequest;
import com.example.product1.core.SanPham.service.SanPhamChiTietService;
import com.example.product1.infrastructure.constant.MappingConstants;
import com.example.product1.utils.Helper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(MappingConstants.API_ADMIN_SANPHAMCHITIET)
@RequiredArgsConstructor
public class SanPhamChiTietController {
    private final SanPhamChiTietService Ser;

    @GetMapping
    public ResponseEntity<?> getALl(){
        return Helper.createResponseEntity(Ser.getALl());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@RequestParam @PathVariable String id){
        return Helper.createResponseEntity(Ser.getById(id));
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody SanPhamChiTietRequest request) {
        return Helper.createResponseEntity(Ser.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody SanPhamChiTietRequest request) {
        return Helper.createResponseEntity(Ser.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        return Helper.createResponseEntity(Ser.delete(id));
    }

    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam(required = false) String keyword) {
        return Helper.createResponseEntity(Ser.search(keyword));
    }
}
