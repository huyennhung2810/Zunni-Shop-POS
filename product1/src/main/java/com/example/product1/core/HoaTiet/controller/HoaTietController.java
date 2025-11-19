package com.example.product1.core.HoaTiet.controller;

import com.example.product1.core.HoaTiet.dto.request.HoaTietRequest;
import com.example.product1.core.HoaTiet.service.HoaTietService;
import com.example.product1.infrastructure.constant.MappingConstants;
import com.example.product1.utils.Helper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(MappingConstants.API_ADMIN_HOATIET)
@RequiredArgsConstructor
public class HoaTietController {
    private final HoaTietService hoaTietService;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody HoaTietRequest r) {
        return Helper.createResponseEntity(hoaTietService.create(r));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody HoaTietRequest r) {
        // ID là String
        return Helper.createResponseEntity(hoaTietService.update(id, r));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        // ID là String
        return Helper.createResponseEntity(hoaTietService.delete(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable String id) {
        // ID là String
        return Helper.createResponseEntity(hoaTietService.getById(id));
    }

    @GetMapping
    public ResponseEntity<?> getAllCustomers() {
        return Helper.createResponseEntity(hoaTietService.getAll());
    }

    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam(required = false) String keyword) {
        return Helper.createResponseEntity(hoaTietService.search(keyword));
    }
}
