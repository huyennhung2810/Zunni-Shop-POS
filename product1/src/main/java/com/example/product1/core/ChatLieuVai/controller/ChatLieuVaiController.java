package com.example.product1.core.ChatLieuVai.controller;

import com.example.product1.core.ChatLieuVai.dto.request.ChatLieuVaiRequest;
import com.example.product1.core.ChatLieuVai.service.ChatLieuVaiService;
import com.example.product1.infrastructure.constant.MappingConstants;
import com.example.product1.utils.Helper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(MappingConstants.API_ADMIN_CHATLIEUVAI)
@RequiredArgsConstructor
public class ChatLieuVaiController {

    private final ChatLieuVaiService Ser;

    @PostMapping
    public ResponseEntity<?> add (@Valid @RequestBody ChatLieuVaiRequest r) {
        return Helper.createResponseEntity(Ser.add(r));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update (@PathVariable String id,@Valid @RequestBody ChatLieuVaiRequest r) {
        return Helper.createResponseEntity(Ser.update(id, r));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete (@PathVariable String id) {
        return Helper.createResponseEntity(Ser.delete(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable String id) {
        return Helper.createResponseEntity(Ser.getById(id));
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return Helper.createResponseEntity(Ser.getAll());
    }

    @GetMapping("/search")
    public ResponseEntity<?> search(@RequestParam(required = false) String keyword) {
        return Helper.createResponseEntity(Ser.search(keyword));
    }
}
