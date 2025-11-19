package com.example.product1.core.MauSac.controller;

import com.example.product1.core.MauSac.dto.request.MauSacRequest;
import com.example.product1.core.MauSac.service.MauSacService;
import com.example.product1.infrastructure.constant.MappingConstants;
import com.example.product1.utils.Helper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(MappingConstants.API_ADMIN_MAUSAC)
@RequiredArgsConstructor
public class MauSacController {
    private final MauSacService msSer;

    @PostMapping
    public ResponseEntity<?> add (@Valid @RequestBody MauSacRequest r){
        return Helper.createResponseEntity(msSer.add(r));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update (@PathVariable String id, @Valid @RequestBody MauSacRequest r){
        return Helper.createResponseEntity(msSer.update(id, r));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        // ID là String
        return Helper.createResponseEntity(msSer.delete(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable String id) {
        // ID là String
        return Helper.createResponseEntity(msSer.getById(id));
    }

    @GetMapping
    public ResponseEntity<?> getAllCustomers() {
        return Helper.createResponseEntity(msSer.getAll());
    }

    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam(required = false) String keyword) {
        return Helper.createResponseEntity(msSer.search(keyword));
    }
}
