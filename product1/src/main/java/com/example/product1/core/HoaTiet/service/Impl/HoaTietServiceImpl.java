package com.example.product1.core.HoaTiet.service.Impl;

import com.example.product1.core.HoaTiet.dto.request.HoaTietRequest;
import com.example.product1.core.HoaTiet.dto.response.HoaTietResponse;
import com.example.product1.core.HoaTiet.service.HoaTietService;
import com.example.product1.core.common.base.ResponseObject;
import com.example.product1.entity.HoaTiet;
import com.example.product1.infrastructure.exception.NotFoundException; // Giả định
import com.example.product1.repository.HoaTietRepository;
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
public class HoaTietServiceImpl implements HoaTietService {

    // Đổi tên biến Ser thành hoaTietRepository cho dễ đọc
    private final HoaTietRepository hoaTietRepository;

    // --- MAPPING HELPERS ---

    private HoaTietResponse mapToResponse(HoaTiet ht) {
        HoaTietResponse dto = new HoaTietResponse();

        dto.setId(ht.getId());
        dto.setMaHoaTiet(ht.getMaHoaTiet());
        dto.setTenHoaTiet(ht.getTenHoaTiet());

        // Ánh xạ trạng thái Short sang String
        dto.setTrangThai(ht.getTrangThai() != null && ht.getTrangThai() == 1 ? "Hoạt động" : "Không hoạt động");
        dto.setCreatedDate(ht.getCreatedDate());
        return dto;
    }

    private HoaTiet mapToEntity(HoaTietRequest request) {
        HoaTiet entity = new HoaTiet();

        entity.setMaHoaTiet(request.getMaHoaTiet());
        entity.setTenHoaTiet(request.getTenHoaTiet());
        // Giữ nguyên là Short từ Request
        entity.setTrangThai(request.getTrangThai());

        return entity;
    }

    // --- CRUD IMPLEMENTATION ---

    @Override
    public ResponseObject<HoaTietResponse> create(HoaTietRequest request) {
        if (hoaTietRepository.findByMaHoaTiet(request.getMaHoaTiet()).isPresent()) {
            return ResponseObject.error("Mã Họa tiết đã tồn tại.", HttpStatus.BAD_REQUEST);
        }

        HoaTiet ht = mapToEntity(request);
        ht.setTrangThai((short) 1);
        ht.setCreatedDate(System.currentTimeMillis());

        hoaTietRepository.save(ht);

        return ResponseObject.success("Tạo Họa tiết thành công.", mapToResponse(ht));
    }

    @Override
    public ResponseObject<HoaTietResponse> update(String id, HoaTietRequest request) {

        HoaTiet ht = hoaTietRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Họa tiết có ID: " + id));

        if (!ht.getMaHoaTiet().equals(request.getMaHoaTiet())) {
            if (hoaTietRepository.findByMaHoaTiet(request.getMaHoaTiet()).isPresent()) {
                return ResponseObject.error("Mã Họa tiết đã tồn tại.", HttpStatus.BAD_REQUEST);
            }
        }
        ht.setMaHoaTiet(request.getMaHoaTiet());
        ht.setTenHoaTiet(request.getTenHoaTiet());
        ht.setTrangThai(request.getTrangThai());


        hoaTietRepository.save(ht);

        return ResponseObject.success("Cập nhật Họa tiết thành công.", mapToResponse(ht));
    }

    @Override
    public ResponseObject<HoaTietResponse> delete(String id) {
        HoaTiet ht = hoaTietRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Họa tiết có ID: " + id));

        // 2. Xóa mềm: Chuyển trạng thái về 0 (Không hoạt động)
        ht.setTrangThai((short) 0);
        hoaTietRepository.save(ht);

        return ResponseObject.success("Chuyển trạng thái Họa tiết thành công.", mapToResponse(ht));
    }

    @Override
    public ResponseObject<HoaTietResponse> getById(String id) {
        HoaTiet ht = hoaTietRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Họa tiết có ID: " + id));

        // 2. Mapping và trả về
        return ResponseObject.success("Lấy Họa tiết thành công.", mapToResponse(ht));
    }

    @Override
    public ResponseObject<List<HoaTietResponse>> getAll() {

        List<HoaTietResponse> list = hoaTietRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Lấy tất cả Họa tiết thành công.", list);
    }

    @Override
    public ResponseObject<List<HoaTietResponse>> search(String keyword) {
        String trimmedKeyword = StringUtils.hasText(keyword) ? keyword.trim() : null;
        List<HoaTiet> listHT = hoaTietRepository.searchHoaTiet(trimmedKeyword);
        List<HoaTietResponse> lists = listHT.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Tìm kiếm họa tiết thành công", lists);
    }
}