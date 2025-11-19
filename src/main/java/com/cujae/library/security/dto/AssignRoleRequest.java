package com.cujae.library.security.dto;

public record AssignRoleRequest(
        Long roleId,
        Long assignedByUserId
) {}