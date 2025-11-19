package com.example.product1.core.KichThuoc.service.Impl;

import com.example.product1.core.KichThuoc.dto.request.KichThuocRequest;
import com.example.product1.core.KichThuoc.dto.response.KichThuocResponse;
import com.example.product1.core.KichThuoc.service.KichThuocService;
import com.example.product1.core.common.base.ResponseObject;
import com.example.product1.entity.KichThuoc;
import com.example.product1.infrastructure.exception.NotFoundException;
import com.example.product1.repository.KichThuocRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class KichThuocServiceImpl implements KichThuocService {
    private final KichThuocRepository re;

    private KichThuocResponse mapToResponse(KichThuoc kt) {
        KichThuocResponse r = new KichThuocResponse();
        r.setId(kt.getId());
        r.setMaKichThuoc(kt.getMaKichThuoc());
        r.setTenKichThuoc(kt.getTenKichThuoc());
        r.setTrangThai(kt.getTrangThai() != null && kt.getTrangThai() == 1 ? "Hoạt động" : "Không hoạt động");
        r.setCreatedDate(kt.getCreatedDate());
        return r;
    }

    private KichThuoc mapToEntity(KichThuocRequest r) {
        KichThuoc kt = new KichThuoc();
        kt.setMaKichThuoc(r.getMaKichThuoc());
        kt.setTenKichThuoc(r.getTenKichThuoc());
        kt.setTrangThai(r.getTrangThai());
        return kt;
    }

    @Override
    public ResponseObject<List<KichThuocResponse>> getAll() {
        List<KichThuocResponse> lists = re.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Lấy tất cả Kích thước thành công", lists);
    }

    @Override
    public ResponseObject<KichThuocResponse> getById(String id) {
        KichThuoc kt = re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy kích thước có ID: " + id));

        return ResponseObject.success("Lấy chất liệu vải thành công", mapToResponse(kt));
    }

    @Override
    public ResponseObject<KichThuocResponse> add(KichThuocRequest r) {
        if (re.findByMaKichThuoc(r.getMaKichThuoc()).isPresent()) {
            return ResponseObject.error("Mã kích thước đã tồn tại.", HttpStatus.BAD_REQUEST);
        }

        // 2. Mapping và thiết lập dữ liệu tự sinh
        KichThuoc kt = mapToEntity(r);

        kt.setTrangThai((short) 1);
        kt.setCreatedDate(System.currentTimeMillis());
        re.save(kt);

        return ResponseObject.success("Tạo Kích thước thành công.", mapToResponse(kt));

    }

    @Override
    public ResponseObject<KichThuocResponse> update(String id, KichThuocRequest r) {
        KichThuoc kt = re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Kích thước có ID: " + id));

        if (!kt.getMaKichThuoc().equals(r.getMaKichThuoc())) {
            if (re.findByMaKichThuoc(r.getMaKichThuoc()).isPresent()) {
                return ResponseObject.error("Mã Kích thước đã tồn tại.", HttpStatus.BAD_REQUEST);
            }
        }
        kt.setMaKichThuoc(r.getMaKichThuoc());
        kt.setTenKichThuoc(r.getTenKichThuoc());
        kt.setTrangThai(r.getTrangThai());

        re.save(kt);

        return ResponseObject.success("Cập nhật Kích thước thành công.", mapToResponse(kt));

    }

    @Override
    public ResponseObject<KichThuocResponse> delete(String id) {
        // 1. Tìm kiếm
        KichThuoc kt = re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy kích thước có ID: " + id));

        // 2. Xóa mềm: Chuyển trạng thái về 0 (Không hoạt động)
        kt.setTrangThai((short) 0);
        re.save(kt);

        return ResponseObject.success("Chuyển trạng thái Kích thước thành công.", mapToResponse(kt));

    }

    @Override
    public ResponseObject<List<KichThuocResponse>> search(String keyword) {
        String streamKeyword = StringUtils.hasText(keyword) ? keyword : null;

        List<KichThuocResponse> lists = re.searchKichThuoc(streamKeyword).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseObject.success("Tìm kiếm kích thước thành công.", lists);
    }


}
