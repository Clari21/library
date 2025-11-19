package com.cujae.library.security.service;

import com.cujae.library.security.dto.UserDto;
import com.cujae.library.security.domain.UserEntity;

import java.util.List;

public interface UserService {

    // Crea usuario si no existe (por ldap_uid), o lanza Conflict si ya hay uno activo
    UserDto create(UserDto request);

    // “Ensure” para más adelante (LDAP): crea o re-activa por ldap_uid
    UserEntity ensureLocalByLdap(String ldapUid, String firstName, String lastName, String email);

    UserDto getById(Long id);

    List<UserDto> listActive();

    // Borrado lógico
    void softDelete(Long id);

    // Reactivar un usuario borrado lógicamente
    UserDto restore(Long id);

    // Actualizar datos básicos (no toca ldap_uid)
    UserDto updateBasics(Long id, UserDto request);
}
