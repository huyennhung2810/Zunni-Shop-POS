package com.example.product1.core.SanPham.service.Impl;

import com.example.product1.core.SanPham.dto.request.SanPhamRequest;
import com.example.product1.core.SanPham.dto.response.SanPhamResponse;
import com.example.product1.core.SanPham.service.SanPhamService;
import com.example.product1.core.common.base.ResponseObject;
import com.example.product1.entity.KieuDang;
import com.example.product1.entity.SanPham;
import com.example.product1.infrastructure.exception.NotFoundException;
import com.example.product1.repository.SanPhamRepository;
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
public class SanPhamServiceImpl implements SanPhamService {

    private final SanPhamRepository re;

    private SanPhamResponse mapToResponse(SanPham sp) {
        SanPhamResponse r = new SanPhamResponse();
        r.setId(sp.getId());
        r.setMaSanPham(sp.getMaSanPham());
        r.setTenSanPham(sp.getTenSanPham());
        r.setTrangThai(sp.getTrangThai() != null && sp.getTrangThai() == 1 ? "Hoạt động" : "Không hoạt động");
        r.setCreatedDate(sp.getCreatedDate());
        return r;
    }

    private SanPham mapToEntity(SanPhamRequest r) {
        SanPham sp = new SanPham();
        sp.setMaSanPham(r.getMaSanPham());
        sp.setTenSanPham(r.getTenSanPham());
        sp.setTrangThai(r.getTrangThai());
        return sp;
    }
    @Override
    public ResponseObject<List<SanPhamResponse>> getALl() {
        List<SanPhamResponse> lists = re.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Lấy tất cả sản phẩm thành công", lists);
    }

    @Override
    public ResponseObject<SanPhamResponse> create(SanPhamRequest request) {
        if(re.findByMaSanPham(request.getMaSanPham()).isPresent()){
            return ResponseObject.error("Mã sản phẩm đã tồn tại", HttpStatus.BAD_REQUEST);
        }

        SanPham sp = mapToEntity(request);
        sp.setTrangThai((short) 1);
        sp.setCreatedDate(System.currentTimeMillis());
        re.save(sp);
        return ResponseObject.success("Tạo sản phẩm thành công", mapToResponse(sp));
    }

    @Override
    public ResponseObject<SanPhamResponse> update(String id, SanPhamRequest request) {
        SanPham sp = re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy sản phẩm có id:" + id));

        if(!sp.getMaSanPham().equals(request.getMaSanPham())){
            if(re.findByMaSanPham(request.getMaSanPham()).isPresent()){
                return ResponseObject.error("Mã sản phẩm đã tồn tại", HttpStatus.BAD_REQUEST);
            }
        }

        sp.setMaSanPham(request.getMaSanPham());
        sp.setTenSanPham(request.getTenSanPham());
        sp.setTrangThai(request.getTrangThai());
        re.save(sp);
        return ResponseObject.success("Cập nhật sản phẩm thành công", mapToResponse(sp));

    }


    @Override
    public ResponseObject<SanPhamResponse> delete(String id) {
        SanPham sp = re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy sản phẩm có id:" + id));

        sp.setTrangThai((short) 0);
        re.save(sp);
        return ResponseObject.success("Chuyển trạng thái sản phẩm thành công", mapToResponse(sp));
    }

    @Override
    public ResponseObject<SanPhamResponse> getById(String id) {
        SanPham sp = re.findById(id).orElseThrow(() -> new NotFoundException("Không tìm thấy sản phẩm có id: " + id));

        return ResponseObject.success("Lấy sản phẩm thành công", mapToResponse(sp));
    }

    @Override
    public ResponseObject<List<SanPhamResponse>> search(String keyword) {
        String key = StringUtils.hasText(keyword) ? keyword : null;

        List<SanPhamResponse> lists = re.searchSanPham(key).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Tìm kiếm sản phẩm thành công", lists);
    }
}
