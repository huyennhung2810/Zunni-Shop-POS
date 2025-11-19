package com.example.product1.core.KieuDang.service.Impl;

import com.example.product1.core.KieuDang.dto.request.KieuDangRequest;
import com.example.product1.core.KieuDang.dto.response.KieuDangResponse;
import com.example.product1.core.KieuDang.service.KieuDangService;
import com.example.product1.core.common.base.ResponseObject;
import com.example.product1.entity.KieuDang;
import com.example.product1.infrastructure.exception.NotFoundException;
import com.example.product1.repository.KieuDangRepository;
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
public class KieuDangServiceImpl implements KieuDangService {
    private final KieuDangRepository re;

    private KieuDangResponse mapToResponse(KieuDang kd) {
        KieuDangResponse r = new KieuDangResponse();
        r.setId(kd.getId());
        r.setMaKieuDang(kd.getMaKieuDang());
        r.setTenKieuDang(kd.getTenKieuDang());
        r.setTrangThai(kd.getTrangThai() != null && kd.getTrangThai() == 1 ? "Hoạt động" : "Không hoạt động");
        r.setCreatedDate(kd.getCreatedDate());
        return r;
    }

    private KieuDang maptoEntity(KieuDangRequest r) {
        KieuDang k = new KieuDang();
        k.setMaKieuDang(r.getMaKieuDang());
        k.setTenKieuDang(r.getTenKieuDang());
        k.setTrangThai(r.getTrangThai());
        return k;
    }


    @Override
    public ResponseObject<List<KieuDangResponse>> getAll() {
        List<KieuDang> listKD = re.findAll();

        List<KieuDangResponse> lists = listKD.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Lấy tất cả kiểu dáng thành công", lists);
    }

    @Override
    public ResponseObject<KieuDangResponse> getById(String id) {
        KieuDang k = re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy kiểu dáng có id:" + id));

        return ResponseObject.success("Lấy kiểu dáng thành công", mapToResponse(k));
    }

    @Override
    public ResponseObject<KieuDangResponse> add(KieuDangRequest r) {
        if (re.findByMaKieuDang(r.getMaKieuDang()).isPresent()) {
            return ResponseObject.error("Mã Kiểu dáng đã tồn tại.", HttpStatus.BAD_REQUEST);
        }

        // 2. Mapping và thiết lập dữ liệu tự sinh
        KieuDang kd = maptoEntity(r);
        kd.setTrangThai((short) 1);
        kd.setCreatedDate(System.currentTimeMillis());
        re.save(kd);

        return ResponseObject.success("Tạo Kiểu dáng thành công.", mapToResponse(kd));

    }

    @Override
    public ResponseObject<KieuDangResponse> update(String id, KieuDangRequest r) {
        // 1. Tìm kiếm theo ID
        KieuDang kd = re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Kiểu dáng có ID: " + id));

        // 2. Kiểm tra xung đột Mã (nếu mã request khác mã hiện tại)
        if (!kd.getMaKieuDang().equals(r.getMaKieuDang())) {
            if (re.findByMaKieuDang(r.getMaKieuDang()).isPresent()) {
                return ResponseObject.error("Mã Kiểu dáng đã tồn tại.", HttpStatus.BAD_REQUEST);
            }
        }
        // 3. Cập nhật các trường
        kd.setMaKieuDang(r.getMaKieuDang());
        kd.setTenKieuDang(r.getTenKieuDang());
        kd.setTrangThai(r.getTrangThai());

        re.save(kd);

        return ResponseObject.success("Cập nhật Kiểu dáng thành công.", mapToResponse(kd));

    }

    @Override
    public ResponseObject<KieuDangResponse> delete(String id) {
        KieuDang kd = re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy kiểu dáng có id: " + id));

        kd.setTrangThai((short) 0);
        re.save(kd);
        return ResponseObject.success("Chuyển trạng thái kiểu dáng thành công", mapToResponse(kd));
    }

    @Override
    public ResponseObject<List<KieuDangResponse>> search(String keyword) {
        String keywordkd = StringUtils.hasText(keyword) ? keyword : null;

        List<KieuDangResponse> lists = re.searchKieuDang(keywordkd).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Tìm kiểu dáng thành công", lists);
    }
}
