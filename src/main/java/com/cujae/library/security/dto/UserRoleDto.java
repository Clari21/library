package com.cujae.library.security.dto;

import java.time.Instant;

public record UserRoleDto(
        Long id,
        Long userId,
        Long roleId,
        String roleName,
        Boolean active,
        Long assignedBy,
        Instant assignedAt
) {}