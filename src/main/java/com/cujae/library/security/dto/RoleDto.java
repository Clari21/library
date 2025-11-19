package com.cujae.library.security.dto;

public record RoleDto(
        Long id,
        String name,
        String description,
        String status
) {}