package com.jfs57.auth_service.dto;

import com.jfs57.auth_service.entity.Role;
import java.time.LocalDateTime;

public record UserSummaryResponse(
        Long userId,
        String name,
        String email,
        Role role,
        LocalDateTime createdAt
) {
}