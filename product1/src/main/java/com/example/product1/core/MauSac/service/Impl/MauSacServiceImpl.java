package com.example.product1.core.MauSac.service.Impl;

import com.example.product1.core.KieuDang.dto.response.KieuDangResponse;
import com.example.product1.core.MauSac.dto.request.MauSacRequest;
import com.example.product1.core.MauSac.dto.response.MauSacResponse;
import com.example.product1.core.MauSac.service.MauSacService;
import com.example.product1.core.common.base.ResponseObject;
import com.example.product1.entity.MauSac;
import com.example.product1.infrastructure.exception.NotFoundException;
import com.example.product1.repository.MauSacRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MauSacServiceImpl implements MauSacService {
    private final MauSacRepository re;

    private MauSacResponse mapToResponse(MauSac ms){
        MauSacResponse r = new MauSacResponse();
        r.setId(ms.getId());
        r.setMaMauSac(ms.getMaMauSac());
        r.setTenMauSac(ms.getTenMauSac());
        r.setTrangThai(ms.getTrangThai() != null && ms.getTrangThai() == 1 ? "Hoạt động" : "Không hoạt động");
        r.setCreatedDate(ms.getCreatedDate());
        return r;
    }

    private MauSac mapToEntity(MauSacRequest r){
        MauSac ms = new MauSac();

        ms.setMaMauSac(r.getMaMauSac());
        ms.setTenMauSac(r.getTenMauSac());
        ms.setTrangThai(r.getTrangThai());
        return ms;
    }

    @Override
    public ResponseObject<MauSacResponse> add(MauSacRequest r) {
        if(re.findByMaMauSac(r.getMaMauSac()).isPresent()){
            return ResponseObject.error("Mã màu sắc đã tồn tại", HttpStatus.BAD_REQUEST);
        }
        MauSac ms = mapToEntity(r);
        ms.setTrangThai((short) 1);
        ms.setCreatedDate(System.currentTimeMillis());

        MauSac saved = re.save(ms);
        return ResponseObject.success("Tạo họa tiết thành công", mapToResponse(saved));
    }

    @Override
    public ResponseObject<MauSacResponse> update(String id, MauSacRequest r) {
        MauSac ms = re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Màu sắc có ID: " + id));

        // 2. Kiểm tra xung đột Mã Họa tiết (nếu mã request khác mã hiện tại)
        if (!ms.getMaMauSac().equals(r.getMaMauSac())) {
            if (re.findByMaMauSac(r.getMaMauSac()).isPresent()) {
                return ResponseObject.error("Mã màu sắc đã tồn tại.", HttpStatus.BAD_REQUEST);
            }
        }

        // 3. Cập nhật các trường
        ms.setMaMauSac(r.getMaMauSac());
        ms.setTenMauSac(r.getTenMauSac());
        ms.setTrangThai(r.getTrangThai());
        // Giả định bạn có setLastModifiedDate trong Entity base nếu cần

        MauSac updated = re.save(ms);

        return ResponseObject.success("Cập nhật Màu sắc thành công.", mapToResponse(updated));
    }

    @Override
    public ResponseObject<MauSacResponse> delete(String id) {
        // 1. Tìm kiếm màu sắc
        MauSac ms= re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Màu sắc có ID: " + id));

        // 2. Xóa mềm: Chuyển trạng thái về 0 (Không hoạt động)
        ms.setTrangThai((short) 0);
        MauSac deleteMS = re.save(ms);

        return ResponseObject.success("Chuyển trạng thái Màu sắc thành công.", mapToResponse(deleteMS));
    }

    @Override
    public ResponseObject<List<MauSacResponse>> getAll() {
        // 1. Lấy tất cả Entity
        List<MauSac> listMS = re.findAll();

        // 2. Dùng Stream để Mapping sang DTO Response List
        List<MauSacResponse> list = listMS.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Lấy tất cả Màu sắc thành công.", list);

    }

    @Override
    public ResponseObject<MauSacResponse> getById(String id) {
        // 1. Tìm kiếm Họa tiết
        MauSac ms = re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Màu sắc có ID: " + id));

        // 2. Mapping và trả về
        return ResponseObject.success("Lấy Màu sắc thành công.", mapToResponse(ms));

    }

    @Override
    public ResponseObject<List<MauSacResponse>> search(String keyword) {
        String keywordMS = StringUtils.hasText(keyword) ? keyword : null;
        List<MauSacResponse> lists = re.searchMauSac(keywordMS).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Tìm màu sắc thành công", lists);
    }
}
