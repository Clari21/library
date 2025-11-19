package com.cujae.library.security.service;

import com.cujae.library.security.dto.AssignRoleRequest;
import com.cujae.library.security.dto.UserRoleDto;

import java.util.List;

public interface UserRoleService {
    // asigna (o re-activa si existía soft-deleted)
    UserRoleDto assign(Long userId, AssignRoleRequest req);

    // revoca (soft-delete)
    void revoke(Long userId, Long roleId);

    // desactivar/activar sin borrar
    UserRoleDto setActive(Long userId, Long roleId, boolean active);

    // listar roles activos del usuario
    List<UserRoleDto> listByUser(Long userId);

    // listar usuarios activos de un rol
    List<UserRoleDto> listByRole(Long roleId);
}