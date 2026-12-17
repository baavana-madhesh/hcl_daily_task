
package com.jfs57.auth_service.dto;

import com.jfs57.auth_service.entity.Role;

public record LoginResponse(

        Long userId,
        String name,
        String email,
        Role role,
        String accessToken,
        String tokenType

) {
}
