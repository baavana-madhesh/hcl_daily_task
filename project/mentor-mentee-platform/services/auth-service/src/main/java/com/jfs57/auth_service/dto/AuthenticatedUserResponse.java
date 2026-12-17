package com.jfs57.auth_service.dto;

import java.util.List;

public record AuthenticatedUserResponse(
        String userId,
        List<String> authorities
) {}