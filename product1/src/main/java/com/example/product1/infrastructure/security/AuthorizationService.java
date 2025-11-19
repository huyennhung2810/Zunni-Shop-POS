package com.example.product1.infrastructure.security;

import com.example.product1.utils.UserContextHelper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorizationService {
    public boolean checkRoleAccess(List<String> allowedRoles) {
        List<String> currentUserRoles = UserContextHelper.getCurrentUserRoles();

        boolean hasPermission = currentUserRoles.stream()
                .anyMatch(allowedRoles::contains);

        if (!hasPermission) {
            // Trong môi trường thực, nên ném một Exception bảo mật (Ví dụ: AccessDeniedException)
            throw new org.springframework.security.access.AccessDeniedException(
                    "Bạn không có quyền truy cập chức năng này. Các quyền yêu cầu: " + allowedRoles);
        }
        return true;
    }

    // Hàm tiện ích: Kiểm tra 1 Role cụ thể
    public boolean isAdmin() {
        return UserContextHelper.getCurrentUserRoles().contains("ADMIN");
    }
}
