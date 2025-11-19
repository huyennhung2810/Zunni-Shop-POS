package com.example.product1.core.NhanVien.service.Impl;

import com.example.product1.core.NhanVien.dto.Request.NhanVienRequest;
import com.example.product1.core.NhanVien.dto.Response.NhanVienResponse;
import com.example.product1.core.NhanVien.repository.NhanVienRepository;
import com.example.product1.core.NhanVien.service.NhanVienService;
import com.example.product1.core.common.base.ResponseObject;
import com.example.product1.entity.ChucVu;
import com.example.product1.entity.NhanVien;
import com.example.product1.infrastructure.exception.NotFoundException;
import com.example.product1.repository.ChucVuRepository;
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
public class NhanVienServiceImpl implements NhanVienService {

    private final NhanVienRepository nvRepo;
    private final ChucVuRepository cvuRepo;


    // ...
    private NhanVienResponse mapToResponse(NhanVien nv) {
        NhanVienResponse dto = new NhanVienResponse();

        dto.setId(nv.getId());
        dto.setMaNhanVien(nv.getMaNhanVien());
        dto.setTenNhanVien(nv.getTenNhanVien());
        dto.setNgaySinh(nv.getNgaySinh());
        dto.setGioiTinh(nv.getGioiTinh());
        dto.setDiaChi(nv.getDiaChi());
        dto.setEmail(nv.getEmail());
        dto.setSoDienThoai(nv.getSoDienThoai());

        // Lấy TÊN và ID CHỨC VỤ
        if (nv.getIdChucVu() != null) {
            dto.setTenChucVu(nv.getIdChucVu().getTenChucVu());

            // --- THÊM DÒNG NÀY ---
            dto.setIdChucVu(nv.getIdChucVu().getId());
            // --------------------

        } else {
            dto.setTenChucVu("Không xác định");
            dto.setIdChucVu(null); // Gán null nếu không có
        }

        dto.setTenDangNhap(nv.getTenDangNhap());
        dto.setTrangThai(nv.getTrangThai() != null && nv.getTrangThai() == 1 ? "Hoạt động" : "Không hoạt động");
        dto.setCreatedDate(nv.getCreatedDate());
        return dto;
    }
// ...


    @Override
    public ResponseObject<NhanVienResponse> getById(String id) {
        // 1. Tìm kiếm Nhân viên
        NhanVien nv = nvRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Nhân viên có ID: " + id));

        // 2. Mapping và trả về
        return ResponseObject.success("Lấy Nhân viên thành công.", mapToResponse(nv));
    }

    @Override
    public ResponseObject<List<NhanVienResponse>> getAll() {
        // 1. Lấy tất cả Entity
        List<NhanVien> nhanViens = nvRepo.findAll();

        // 2. Dùng Stream để Mapping sang DTO Response List
        List<NhanVienResponse> list = nhanViens.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Lấy tất cả Nhân viên thành công.", list);
    }






















    private NhanVien mapToEntity(NhanVienRequest request) {
        NhanVien entity = new NhanVien();

        // Gán các trường từ Request sang Entity
        entity.setMaNhanVien(request.getMaNhanVien());
        entity.setTenNhanVien(request.getTenNhanVien());
        entity.setNgaySinh(request.getNgaySinh());
        entity.setGioiTinh(request.getGioiTinh());
        entity.setDiaChi(request.getDiaChi());
        entity.setEmail(request.getEmail());
        entity.setSoDienThoai(request.getSoDienThoai());
        entity.setTenDangNhap(request.getTenDangNhap());
        entity.setMatKhau(request.getMatKhau());
        entity.setTrangThai(request.getTrangThai());
        return entity;
    }
    @Override
    public ResponseObject<NhanVienResponse> create(NhanVienRequest request) {
        // 1. Kiểm tra tồn tại Tên đăng nhập
        if (nvRepo.findByTenDangNhap(request.getTenDangNhap()).isPresent()) {
            return ResponseObject.error("Tên đăng nhập đã tồn tại.", HttpStatus.BAD_REQUEST);
        }

        // 2. Tìm kiếm Chức vụ
        ChucVu chucVu = cvuRepo.findById(request.getIdChucVu())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Chức vụ có ID: " + request.getIdChucVu()));

        // 3. Mapping và thiết lập dữ liệu tự sinh
        NhanVien nv = mapToEntity(request);
        nv.setIdChucVu(chucVu);

        // Thiết lập Mã NV tự sinh
        nv.setMaNhanVien("MNV" + (nvRepo.count() + 1));

        if (nv.getTrangThai() == null) {
            nv.setTrangThai((short) 1); // Mặc định Hoạt động nếu không gửi trạng thái
        }
        nv.setCreatedDate(System.currentTimeMillis());

        NhanVien savedNv = nvRepo.save(nv);

        return ResponseObject.success("Tạo Nhân viên thành công.", mapToResponse(savedNv));
    }

    @Override
    public ResponseObject<NhanVienResponse> update(String id, NhanVienRequest request) {
        // 1. Tìm kiếm Nhân viên
        NhanVien nv = nvRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Nhân viên có ID: " + id));

        // 2. Tìm kiếm Chức vụ mới
        ChucVu chucVu = cvuRepo.findById(request.getIdChucVu())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Chức vụ có ID: " + request.getIdChucVu()));

        // 3. Cập nhật các trường
        nv.setTenNhanVien(request.getTenNhanVien());
        nv.setNgaySinh(request.getNgaySinh());
        nv.setGioiTinh(request.getGioiTinh());
        nv.setDiaChi(request.getDiaChi());
        nv.setEmail(request.getEmail());
        nv.setSoDienThoai(request.getSoDienThoai());
        nv.setIdChucVu(chucVu); // Cập nhật Chức vụ
        nv.setTrangThai(request.getTrangThai());

        // Giữ nguyên TenDangNhap và MatKhau khi cập nhật thông thường

        NhanVien updatedNv = nvRepo.save(nv);

        return ResponseObject.success("Cập nhật Nhân viên thành công.", mapToResponse(updatedNv));
    }

    @Override
    public ResponseObject<NhanVienResponse> delete(String id) {
        // 1. Tìm kiếm Nhân viên
        NhanVien nv = nvRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Nhân viên có ID: " + id));

        // 2. Xóa mềm: Chuyển trạng thái về 0 (Không hoạt động)
        nv.setTrangThai((short) 0);
        NhanVien deletedNv = nvRepo.save(nv);

        return ResponseObject.success("Chuyển trạng thái Nhân viên thành công.", mapToResponse(deletedNv));
    }


    @Override
    public ResponseObject<List<NhanVienResponse>> search(String keyword) {
        String key = StringUtils.hasText(keyword) ? keyword : null;
        List<NhanVienResponse> lists = nvRepo.searchNhanVien(key).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Tìm kiếm nhân viên thành công", lists);
    }
}
