package com.example.product1.core.NhanVien.controller;

import com.example.product1.core.NhanVien.dto.Request.NhanVienRequest;
import com.example.product1.core.NhanVien.service.NhanVienService;
import com.example.product1.infrastructure.constant.MappingConstants;
import com.example.product1.utils.Helper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(MappingConstants.API_ADMIN_NHANVIEN)
@RequiredArgsConstructor
public class NhanVienController {
    private final NhanVienService nvSer;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody NhanVienRequest r) {
        return Helper.createResponseEntity(nvSer.create(r));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody NhanVienRequest r) {
        // ID là String
        return Helper.createResponseEntity(nvSer.update(id, r));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        // ID là String
        return Helper.createResponseEntity(nvSer.delete(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable String id) {
        // ID là String
        return Helper.createResponseEntity(nvSer.getById(id));
    }

    @GetMapping
    public ResponseEntity<?> getAllCustomers() {
        return Helper.createResponseEntity(nvSer.getAll());
    }

    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam(required = false) String keyword) {
        return Helper.createResponseEntity(nvSer.search(keyword));
    }
}
