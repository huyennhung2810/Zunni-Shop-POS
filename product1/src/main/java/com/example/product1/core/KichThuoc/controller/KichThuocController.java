package com.example.product1.core.KichThuoc.controller;

import com.example.product1.core.KichThuoc.dto.request.KichThuocRequest;
import com.example.product1.core.KichThuoc.service.KichThuocService;
import com.example.product1.entity.KichThuoc;
import com.example.product1.infrastructure.constant.MappingConstants;
import com.example.product1.utils.Helper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(MappingConstants.API_ADMIN_KICHTHUOC)
public class KichThuocController {

    private final KichThuocService Ser;

    @PostMapping
    public ResponseEntity<?> add (@Valid @RequestBody KichThuocRequest r) {
        return Helper.createResponseEntity(Ser.add(r));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update (@PathVariable String id,@Valid @RequestBody KichThuocRequest r) {
        return Helper.createResponseEntity(Ser.update(id, r));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete (@PathVariable String id) {
        return Helper.createResponseEntity(Ser.delete(id));
    }

    @GetMapping
    public ResponseEntity<?> getAll () {
        return Helper.createResponseEntity(Ser.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById (@PathVariable String id) {
        return Helper.createResponseEntity(Ser.getById(id));
    }
    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam(required = false) String keyword) {
        return Helper.createResponseEntity(Ser.search(keyword));
    }

}
