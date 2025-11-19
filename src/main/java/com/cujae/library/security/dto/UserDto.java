package com.cujae.library.security.dto;

public record UserDto(
        Long id,
        String ldapUid,
        String firstName,
        String lastName,
        String email,
        String status
) {}
