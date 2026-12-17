
package com.jfs57.auth_service.dto;

import com.jfs57.auth_service.entity.Role;

public record CreateAdminResponse(
        Long userId,
        String name,
        String email,
        Role role,
        String message
) {}
