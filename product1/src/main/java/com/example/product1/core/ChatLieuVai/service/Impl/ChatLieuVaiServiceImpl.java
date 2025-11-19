package com.example.product1.core.ChatLieuVai.service.Impl;

import com.example.product1.core.ChatLieuVai.dto.request.ChatLieuVaiRequest;
import com.example.product1.core.ChatLieuVai.dto.response.ChatLieuVaiResponse;
import com.example.product1.core.ChatLieuVai.service.ChatLieuVaiService;
import com.example.product1.core.common.base.ResponseObject;
import com.example.product1.entity.ChatLieuVai;
import com.example.product1.infrastructure.exception.NotFoundException;
import com.example.product1.repository.ChatLieuVaiRepository;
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
public class ChatLieuVaiServiceImpl implements ChatLieuVaiService {
    private final ChatLieuVaiRepository re;

    private ChatLieuVaiResponse mapToResponse(ChatLieuVai cl) {
        ChatLieuVaiResponse r = new ChatLieuVaiResponse();
        r.setId(cl.getId());
        r.setMaChatLieu(cl.getMaChatLieu());
        r.setTenChatLieu(cl.getTenChatLieu());
        r.setTrangThai(cl.getTrangThai() != null && cl.getTrangThai() == 1 ? "Hoạt động" : "Không hoạt động");
        r.setCreatedDate(cl.getCreatedDate());
        return r;
    }

    private ChatLieuVai mapToEntity(ChatLieuVaiRequest r) {
        ChatLieuVai cl = new ChatLieuVai();
        cl.setMaChatLieu(r.getMaChatLieu());
        cl.setTenChatLieu(r.getTenChatLieu());
        cl.setTrangThai(r.getTrangThai());
        return cl;
    }

    @Override
    public ResponseObject<ChatLieuVaiResponse> add(ChatLieuVaiRequest r) {
        if (re.findByMaChatLieu(r.getMaChatLieu()).isPresent()) {
            return ResponseObject.error("Mã chất liệu đã tồn tại.", HttpStatus.BAD_REQUEST);
        }

        // 2. Mapping và thiết lập dữ liệu tự sinh
        ChatLieuVai clv = mapToEntity(r);

        clv.setTrangThai((short) 1);
        clv.setCreatedDate(System.currentTimeMillis());

        re.save(clv);

        return ResponseObject.success("Tạo Chất liệu vải thành công.", mapToResponse(clv));

    }

    @Override
    public ResponseObject<ChatLieuVaiResponse> update(String id, ChatLieuVaiRequest r) {
        // 1. Tìm kiếm theo ID
        ChatLieuVai clv = re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Chất liệu vải có ID: " + id));

        // 2. Kiểm tra xung đột Mã (nếu mã request khác mã hiện tại)
        if (!clv.getMaChatLieu().equals(r.getMaChatLieu())) {
            if (re.findByMaChatLieu(r.getMaChatLieu()).isPresent()) {
                return ResponseObject.error("Mã chất liệu vải đã tồn tại.", HttpStatus.BAD_REQUEST);
            }
        }

        // 3. Cập nhật các trường
        clv.setMaChatLieu(r.getMaChatLieu());
        clv.setTenChatLieu(r.getTenChatLieu());
        clv.setTrangThai(r.getTrangThai());

        re.save(clv);

        return ResponseObject.success("Cập nhật Chất liệu vải thành công.", mapToResponse(clv));

    }

    @Override
    public ResponseObject<ChatLieuVaiResponse> delete(String id) {
        // 1. Tìm kiếm
        ChatLieuVai clv = re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy chất liệu vải có ID: " + id));

        // 2. Xóa mềm: Chuyển trạng thái về 0 (Không hoạt động)
        clv.setTrangThai((short) 0);
        ChatLieuVai deleted = re.save(clv);

        return ResponseObject.success("Chuyển trạng thái Chất liệu vải thành công.", mapToResponse(deleted));

    }

    @Override
    public ResponseObject<ChatLieuVaiResponse> getById(String id) {
        ChatLieuVai clv = re.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Chất liệu vải có ID: " + id));

        return ResponseObject.success("Lấy Chất liệu vải thành công.", mapToResponse(clv));

    }

    @Override
    public ResponseObject<List<ChatLieuVaiResponse>> getAll() {

        List<ChatLieuVaiResponse> list = re.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ResponseObject.success("Lấy tất cả Chất liệu vải thành công.", list);
    }

    @Override
    public ResponseObject<List<ChatLieuVaiResponse>> search(String keyword) {
        String trimmedKeyword = StringUtils.hasText(keyword) ? keyword.trim() : null;

        List<ChatLieuVaiResponse> listCLV = re.searchChatLieu(trimmedKeyword)
                .stream().map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseObject.success("Tìm kiếm chất liệu vải thành công", listCLV);
    }

}
