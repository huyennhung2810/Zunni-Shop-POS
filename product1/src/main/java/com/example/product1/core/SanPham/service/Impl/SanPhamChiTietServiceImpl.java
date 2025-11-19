package com.example.product1.core.SanPham.service.Impl;

import com.example.product1.core.SanPham.dto.request.SanPhamChiTietRequest;
import com.example.product1.core.SanPham.dto.response.SanPhamChiTietResponse;
import com.example.product1.core.SanPham.service.SanPhamChiTietService; // Bạn cần tạo interface này
import com.example.product1.core.common.base.ResponseObject;
import com.example.product1.entity.*; // Import các entity
import com.example.product1.infrastructure.exception.NotFoundException;
// Import tất cả repository cần thiết
import com.example.product1.repository.ChatLieuVaiRepository;
import com.example.product1.repository.HoaTietRepository;
import com.example.product1.repository.KichThuocRepository;
import com.example.product1.repository.KieuDangRepository;
import com.example.product1.repository.MauSacRepository;
import com.example.product1.repository.SanPhamChiTietRepository;
import com.example.product1.repository.SanPhamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SanPhamChiTietServiceImpl implements SanPhamChiTietService {

    // Inject tất cả các repository cần thiết
    private final SanPhamChiTietRepository spctRepo;
    private final SanPhamRepository sanPhamRepo;
    private final MauSacRepository mauSacRepo;
    private final KichThuocRepository kichThuocRepo;
    private final ChatLieuVaiRepository chatLieuRepo;
    private final KieuDangRepository kieuDangRepo;
    private final HoaTietRepository hoaTietRepo;

    /**
     * Ánh xạ từ Entity SanPhamChiTiet sang DTO SanPhamChiTietResponse (dạng phẳng).
     */
    private SanPhamChiTietResponse mapToResponse(SanPhamChiTiet spct) {
        SanPhamChiTietResponse r = new SanPhamChiTietResponse();

        // 1. Thông tin của chính SanPhamChiTiet
        r.setId(spct.getId());
        r.setMaSanPhamChiTiet(spct.getMaSanPhamChiTiet());
        r.setGiaNhap(spct.getGiaNhap());
        r.setSoLuong(spct.getSoLuong());
        r.setDonGia(spct.getDonGia());
        r.setCreatedDate(spct.getCreatedDate());
        r.setTrangThai(spct.getTrangThai() != null && spct.getTrangThai() == 1 ? "Hoạt động" : "Không hoạt động");

        // 2. Map thông tin từ SanPham (phải kiểm tra null)
        if (spct.getIdSanPham() != null) {
            r.setIdSanPham(spct.getIdSanPham().getId());
            r.setTenSanPham(spct.getIdSanPham().getTenSanPham());
        }

        // 3. Map thông tin từ MauSac (phải kiểm tra null)
        if (spct.getIdMauSac() != null) {
            r.setIdMauSac(spct.getIdMauSac().getId());
            r.setTenMauSac(spct.getIdMauSac().getTenMauSac()); // Giả sử entity có getTenMauSac()
        }

        // 4. Map thông tin từ KichThuoc (phải kiểm tra null)
        if (spct.getIdKichThuoc() != null) {
            r.setIdKichThuoc(spct.getIdKichThuoc().getId());
            r.setTenKichThuoc(spct.getIdKichThuoc().getTenKichThuoc()); // Giả sử entity có getTenKichThuoc()
        }

        // 5. Map thông tin từ ChatLieuVai (phải kiểm tra null)
        if (spct.getIdChatLieu() != null) {
            r.setIdChatLieu(spct.getIdChatLieu().getId());
            r.setTenChatLieu(spct.getIdChatLieu().getTenChatLieu()); // Giả sử entity có getTenChatLieu()
        }

        // 6. Map thông tin từ KieuDang (phải kiểm tra null)
        if (spct.getIdKieuDang() != null) {
            r.setIdKieuDang(spct.getIdKieuDang().getId());
            r.setTenKieuDang(spct.getIdKieuDang().getTenKieuDang()); // Giả sử entity có getTenKieuDang()
        }

        // 7. Map thông tin từ HoaTiet (phải kiểm tra null)
        if (spct.getIdHoaTiet() != null) {
            r.setIdHoaTiet(spct.getIdHoaTiet().getId());
            r.setTenHoaTiet(spct.getIdHoaTiet().getTenHoaTiet()); // Giả sử entity có getTenHoaTiet()
        }

        return r;
    }

    /**
     * Hàm helper để gán các thuộc tính và các entity liên quan từ Request vào Entity.
     * Dùng chung cho cả create và update.
     */
    private void setEntityFromRequest(SanPhamChiTiet spct, SanPhamChiTietRequest request) {
        // Gán các trường thông thường
        spct.setMaSanPhamChiTiet(request.getMaSanPhamChiTiet());
        spct.setGiaNhap(request.getGiaNhap());
        spct.setSoLuong(request.getSoLuong());
        spct.setDonGia(request.getDonGia());

        // Tìm và gán các entity liên quan
        SanPham sp = sanPhamRepo.findById(request.getIdSanPham())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Sản phẩm với id: " + request.getIdSanPham()));
        spct.setIdSanPham(sp);

        MauSac ms = mauSacRepo.findById(request.getIdMauSac())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Màu sắc với id: " + request.getIdMauSac()));
        spct.setIdMauSac(ms);

        KichThuoc kt = kichThuocRepo.findById(request.getIdKichThuoc())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Kích thước với id: " + request.getIdKichThuoc()));
        spct.setIdKichThuoc(kt);

        ChatLieuVai cl = chatLieuRepo.findById(request.getIdChatLieu())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Chất liệu với id: " + request.getIdChatLieu()));
        spct.setIdChatLieu(cl);

        KieuDang kd = kieuDangRepo.findById(request.getIdKieuDang())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Kiểu dáng với id: " + request.getIdKieuDang()));
        spct.setIdKieuDang(kd);

        HoaTiet ht = hoaTietRepo.findById(request.getIdHoaTiet())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Họa tiết với id: " + request.getIdHoaTiet()));
        spct.setIdHoaTiet(ht);
    }

    /**
     * Hàm helper để kiểm tra xem một biến thể (variant) đã tồn tại hay chưa.
     */
    private Optional<SanPhamChiTiet> findExistingVariant(SanPhamChiTietRequest request) {
        // Giả sử repository của bạn có phương thức này (JPA tự sinh)
        return spctRepo.findByIdSanPhamIdAndIdMauSacIdAndIdKichThuocIdAndIdChatLieuIdAndIdKieuDangIdAndIdHoaTietId(
                request.getIdSanPham(),
                request.getIdMauSac(),
                request.getIdKichThuoc(),
                request.getIdChatLieu(),
                request.getIdKieuDang(),
                request.getIdHoaTiet()
        );
    }

    // --- Các phương thức CRUD theo mẫu ---

    @Override
    public ResponseObject<List<SanPhamChiTietResponse>> getALl() {
        List<SanPhamChiTietResponse> lists = spctRepo.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseObject.success("Lấy tất cả chi tiết sản phẩm thành công", lists);
    }

    @Override
    public ResponseObject<SanPhamChiTietResponse> create(SanPhamChiTietRequest request) {
        // 1. Kiểm tra trùng mã (giống mẫu)
        if (spctRepo.findByMaSanPhamChiTiet(request.getMaSanPhamChiTiet()).isPresent()) {
            return ResponseObject.error("Mã chi tiết sản phẩm đã tồn tại", HttpStatus.BAD_REQUEST);
        }

        // 2. Kiểm tra trùng lặp biến thể (logic nghiệp vụ quan trọng)
        if (findExistingVariant(request).isPresent()) {
            return ResponseObject.error("Biến thể sản phẩm (tổ hợp các thuộc tính) này đã tồn tại", HttpStatus.BAD_REQUEST);
        }

        SanPhamChiTiet spct = new SanPhamChiTiet();

        // 3. Gán dữ liệu từ request vào entity
        setEntityFromRequest(spct, request);

        // 4. Set các giá trị mặc định (giống mẫu)
        spct.setTrangThai((short) 1);
        spct.setCreatedDate(System.currentTimeMillis());

        spctRepo.save(spct);
        return ResponseObject.success("Tạo chi tiết sản phẩm thành công", mapToResponse(spct));
    }

    @Override
    public ResponseObject<SanPhamChiTietResponse> update(String id, SanPhamChiTietRequest request) {
        // 1. Tìm entity (giống mẫu)
        SanPhamChiTiet spct = spctRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy chi tiết sản phẩm có id:" + id));

        // 2. Kiểm tra trùng mã nếu mã có thay đổi (giống mẫu)
        if (!spct.getMaSanPhamChiTiet().equals(request.getMaSanPhamChiTiet())) {
            if (spctRepo.findByMaSanPhamChiTiet(request.getMaSanPhamChiTiet()).isPresent()) {
                return ResponseObject.error("Mã chi tiết sản phẩm đã tồn tại", HttpStatus.BAD_REQUEST);
            }
        }

        // 3. Kiểm tra trùng lặp biến thể
        Optional<SanPhamChiTiet> existingVariant = findExistingVariant(request);
        if (existingVariant.isPresent() && !existingVariant.get().getId().equals(id)) {
            // Nếu tìm thấy biến thể đã tồn tại, VÀ nó không phải là chính entity đang sửa
            return ResponseObject.error("Biến thể sản phẩm (tổ hợp các thuộc tính) này đã tồn tại", HttpStatus.BAD_REQUEST);
        }

        // 4. Gán dữ liệu mới
        setEntityFromRequest(spct, request);
        spct.setTrangThai(request.getTrangThai()); // Cập nhật trạng thái từ request

        spctRepo.save(spct);
        return ResponseObject.success("Cập nhật chi tiết sản phẩm thành công", mapToResponse(spct));
    }

    @Override
    public ResponseObject<SanPhamChiTietResponse> delete(String id) {
        // 1. Tìm entity (giống mẫu)
        SanPhamChiTiet spct = spctRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy chi tiết sản phẩm có id:" + id));

        // 2. Soft delete (giống mẫu)
        spct.setTrangThai((short) 0);
        spctRepo.save(spct);
        return ResponseObject.success("Chuyển trạng thái chi tiết sản phẩm thành công", mapToResponse(spct));
    }

    @Override
    public ResponseObject<SanPhamChiTietResponse> getById(String id) {
        // 1. Tìm entity (giống mẫu)
        SanPhamChiTiet spct = spctRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy chi tiết sản phẩm có id: " + id));

        // 2. Trả về
        return ResponseObject.success("Lấy chi tiết sản phẩm thành công", mapToResponse(spct));
    }

    @Override
    public ResponseObject<List<SanPhamChiTietResponse>> search(String keyword) {
        // (Giống mẫu)
        String key = StringUtils.hasText(keyword) ? keyword : null;

        // Giả sử bạn có phương thức searchSanPhamChiTiet(key) trong repository
        List<SanPhamChiTietResponse> lists = spctRepo.searchSanPhamChiTiet(key).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Tìm kiếm chi tiết sản phẩm thành công", lists);
    }
}