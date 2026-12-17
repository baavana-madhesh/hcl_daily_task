package com.jfs57.auth_service.dto;

import java.util.List;

public record UserPageResponse(
        List<UserSummaryResponse> users,
        int currentPage,
        int pageSize,
        long totalElements,
        int totalPages,
        boolean last
) {
}