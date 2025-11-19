//package com.example.product1.core.PhieuGiamGia.controller;
//
//
//import com.example.product1.core.PhieuGiamGia.dto.request.PhieuGiamGiaRequest;
//import com.example.product1.core.PhieuGiamGia.service.PhieuGiamGiaService;
//import com.example.product1.infrastructure.constant.MappingConstants;
//import com.example.product1.utils.Helper;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequiredArgsConstructor
//@RequestMapping(MappingConstants.API_ADMIN_PHIEUGIAMGIA)
//public class PhieuGiamGiaController {
//
//    private final PhieuGiamGiaService Ser;
//
//    @GetMapping
//    public ResponseEntity<?> getALl(PhieuGiamGiaRequest r){
//        return Helper.createResponseEntity(Ser.getALl());
//    }
//
//    @GetMapping("{id}")
//    public ResponseEntity<?> getById(@PathVariable String id) {
//        return Helper.createResponseEntity(Ser.getById(id));
//    }
//
//    @PostMapping
//    public ResponseEntity<?> add(@Valid @RequestBody PhieuGiamGiaRequest r) {
//        return Helper.createResponseEntity(Ser.add(r));
//    }
//
//    @PostMapping("{id}")
//    public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody PhieuGiamGiaRequest r) {
//        return Helper.createResponseEntity(Ser.update(id, r));
//    }
//
//    @GetMapping("{id}")
//    public ResponseEntity<?> remove (@PathVariable String id) {
//        return Helper.createResponseEntity(Ser.remove(id));
//    }
//
//    @GetMapping("search")
//    public ResponseEntity<?> search(@RequestParam(required = false) String keyword) {
//        return Helper.createResponseEntity(Ser.search(keyword));
//    }
//}
