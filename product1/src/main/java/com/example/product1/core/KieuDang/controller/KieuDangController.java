package com.example.product1.core.KieuDang.controller;

import com.example.product1.core.KieuDang.dto.request.KieuDangRequest;
import com.example.product1.core.KieuDang.service.KieuDangService;
import com.example.product1.infrastructure.constant.MappingConstants;
import com.example.product1.utils.Helper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(MappingConstants.API_ADMIN_KIEUDANG)
public class KieuDangController {
    private final KieuDangService Ser;

    @GetMapping
    public ResponseEntity<?> GetAll() {
        return Helper.createResponseEntity(Ser.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> GetById(@RequestParam String id) {
        return Helper.createResponseEntity(Ser.getById(id));
    }

    @PostMapping
    public ResponseEntity<?> Add(@Valid @RequestBody KieuDangRequest r) {
        return Helper.createResponseEntity(Ser.add(r));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> Update(@PathVariable String id,@Valid @RequestBody KieuDangRequest r) {
        return Helper.createResponseEntity(Ser.update(id, r));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> Delete(@PathVariable String id) {
        return Helper.createResponseEntity(Ser.delete(id));
    }

    @GetMapping("/search")
    public ResponseEntity<?> Search(@RequestParam(required = false) String keyword) {
        return Helper.createResponseEntity(Ser.search(keyword));
    }
}
