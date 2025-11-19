package com.example.product1.core.KhachHang.service.Impl;

import com.example.product1.core.KhachHang.dto.LichSuGiaoDichDTO;
import com.example.product1.core.KhachHang.dto.Request.KhachHangRequest;
import com.example.product1.core.KhachHang.dto.Response.KhachHangDetailResponse;
import com.example.product1.core.KhachHang.dto.Response.KhachHangResponse;
import com.example.product1.core.KhachHang.repository.KhachHangRepository;
import com.example.product1.core.KhachHang.service.KhachHangService;
import com.example.product1.core.common.base.ResponseObject;
import com.example.product1.entity.HoaDon;
import com.example.product1.entity.KhachHang;
import com.example.product1.infrastructure.exception.NotFoundException;
import com.example.product1.repository.HoaDonChiTietRepository;
import com.example.product1.repository.HoaDonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class KhachHangServiceImpl implements KhachHangService {

    private final KhachHangRepository khachHangRepository;
    private final HoaDonChiTietRepository hoaDonChiTietRepository;
    private final HoaDonRepository hoaDonRepository; // <-- ĐÃ KHẮC PHỤC LỖI THIẾU DEPENDENCY

    // --- MAPPING HELPERS ---

    private KhachHangResponse mapToResponse(KhachHang kh) {
        KhachHangResponse dto = new KhachHangResponse();

        dto.setId(kh.getId());
        dto.setMaKhachHang(kh.getMaKhachHang());
        dto.setTenKhachHang(kh.getTenKhachHang());
        dto.setSoDienThoai(kh.getSoDienThoai());
        dto.setEmail(kh.getEmail());
        dto.setGioiTinh(kh.getGioiTinh() != null && kh.getGioiTinh() ? "Nam" : "Nữ");
        dto.setTrangThai(kh.getTrangThai() != null && kh.getTrangThai() == 1 ? "Hoạt động" : "Không hoạt động");
        dto.setCreatedDate(kh.getCreatedDate());
        return dto;
    }

    private KhachHang mapToEntity(KhachHangRequest request) {
        KhachHang entity = new KhachHang();
        entity.setTenKhachHang(request.getTenKhachHang());
        entity.setSoDienThoai(request.getSoDienThoai());
        entity.setEmail(request.getEmail());
        entity.setGioiTinh(request.getGioiTinh());
        entity.setTrangThai(request.getTrangThai());
        return entity;
    }

    // --- CRUD METHODS ---

    @Override
    public ResponseObject<KhachHangResponse> create(KhachHangRequest request) {
        if (khachHangRepository.findBySoDienThoai(request.getSoDienThoai()).isPresent()) {
            return ResponseObject.error("Số điện thoại đã tồn tại.", HttpStatus.BAD_REQUEST);
        }

        KhachHang kh = mapToEntity(request);
        kh.setMaKhachHang("MKH" + (khachHangRepository.count() + 1));
        kh.setTrangThai((short) 1);
        kh.setCreatedDate(System.currentTimeMillis());

        khachHangRepository.save(kh);

        return ResponseObject.success("Tạo Khách hàng thành công.", mapToResponse(kh));
    }

    @Override
    public ResponseObject<KhachHangResponse> update(String id, KhachHangRequest request) {
        KhachHang kh = khachHangRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Khách hàng có ID: " + id));

        kh.setTenKhachHang(request.getTenKhachHang());
        kh.setSoDienThoai(request.getSoDienThoai());
        kh.setEmail(request.getEmail());
        kh.setGioiTinh(request.getGioiTinh());
        kh.setTrangThai(request.getTrangThai());

        khachHangRepository.save(kh);

        return ResponseObject.success("Cập nhật Khách hàng thành công.", mapToResponse(kh));
    }

    @Override
    public ResponseObject<KhachHangResponse> delete(String id) {
        KhachHang kh = khachHangRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Khách hàng có ID: " + id));

        kh.setTrangThai((short) 0);
        khachHangRepository.save(kh);

        return ResponseObject.success("Chuyển trạng thái Khách hàng thành công.", mapToResponse(kh));
    }

    @Override
    public ResponseObject<KhachHangResponse> getById(String id) {
        // KHÔNG CẦN CHUYỂN ĐỔI: Đảm bảo Repository nhận String ID.
        KhachHang kh = khachHangRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Khách hàng có ID: " + id));

        return ResponseObject.success("Lấy Khách hàng thành công.", mapToResponse(kh));
    }

    @Override
    public ResponseObject<List<KhachHangResponse>> getAll() {
        List<KhachHangResponse> list = khachHangRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Lấy tất cả Khách hàng thành công.", list);
    }

    @Override
    public ResponseObject<List<KhachHangResponse>> search(String keyword) {
        // 1. Chuẩn hóa keyword: null hoặc đã được trim
        String trimmedKeyword = StringUtils.hasText(keyword) ? keyword.trim() : null;

        // 2. TÌM KIẾM TỐI ƯU: Gọi Repository để DB thực hiện lọc
        List<KhachHang> khachHangList = khachHangRepository.searchKhachHang(trimmedKeyword);

        // 3. Mapping và trả về
        List<KhachHangResponse> responseList = khachHangList.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Tìm kiếm Khách hàng thành công.", responseList);
    }

    // --- LẤY CHI TIẾT & LỊCH SỬ GIAO DỊCH ---

    @Override
    public ResponseObject<KhachHangDetailResponse> getDetailWithHistory(String id) {
        // 1. Lấy thông tin khách hàng
        KhachHang kh = khachHangRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Khách hàng có ID: " + id));

        List<HoaDon> hoaDons = hoaDonRepository.findByIdKhachHang_IdOrderByCreatedDateDesc(id);

        // 2. Tính toán Lịch sử giao dịch
        List<LichSuGiaoDichDTO> lichSuList = hoaDons.stream()
                .map(hd -> {
                    // ĐÃ SỬA: Tính toán tổng tiền từ HoaDonChiTietRepository
                    BigDecimal tongTienHang = hoaDonChiTietRepository.calculateTongTienHangByHoaDonId(hd.getId());

                    LichSuGiaoDichDTO dto = new LichSuGiaoDichDTO();
                    dto.setMaHoaDon(hd.getMaHoaDon());
                    dto.setNgayTao(hd.getCreatedDate());
                    dto.setTongTienHang(tongTienHang);
                    dto.setTongThanhToan(tongTienHang);
                    dto.setTrangThaiHoaDon(hd.getTrangThai() != null && hd.getTrangThai() == 1 ? "Đã thanh toán" : "Chờ thanh toán");

                    // Xử lý TenNhanVien an toàn
                    if (hd.getIdNhanVien() != null && hd.getIdNhanVien().getTenNhanVien() != null) {
                        dto.setTenNhanVien(hd.getIdNhanVien().getTenNhanVien());
                    } else {
                        dto.setTenNhanVien("N/A");
                    }

                    return dto;
                })
                .collect(Collectors.toList());

        // 3. Xây dựng Response
        // ĐÃ SỬA: Thêm tham số 'kh' vào mapToResponse để chuyển đổi Entity sang DTO cơ bản
        KhachHangResponse baseInfo = mapToResponse(kh);

        KhachHangDetailResponse response = new KhachHangDetailResponse();

        response.setId(baseInfo.getId());
        response.setMaKhachHang(baseInfo.getMaKhachHang());
        response.setTenKhachHang(baseInfo.getTenKhachHang());
        response.setSoDienThoai(baseInfo.getSoDienThoai());
        response.setEmail(baseInfo.getEmail());
        response.setGioiTinh(baseInfo.getGioiTinh());
        response.setTrangThai(baseInfo.getTrangThai());
        response.setCreatedDate(baseInfo.getCreatedDate());

        response.setLichSuGiaoDich(lichSuList);
        response.setTongSoDon((long) hoaDons.size());

        // ĐÃ SỬA: Return statement hoàn chỉnh
        return ResponseObject.success("Lấy chi tiết Khách hàng và lịch sử thành công.", response);
    }
}