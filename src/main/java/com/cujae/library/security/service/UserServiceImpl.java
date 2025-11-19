package com.cujae.library.security.service;

import com.cujae.library.security.dto.UserDto;
import com.cujae.library.security.domain.UserEntity;
import com.cujae.library.security.exception.ConflictException;
import com.cujae.library.security.exception.NotFoundException;
import com.cujae.library.security.mapper.UserMapper;
import com.cujae.library.security.repository.UserRepository;
import com.cujae.library.security.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDto create(UserDto request) {
        if (request.ldapUid() == null || request.ldapUid().isBlank()) {
            throw new IllegalArgumentException("ldapUid es requerido");
        }
        if (userRepository.existsByLdapUidAndDeletedAtIsNull(request.ldapUid())) {
            throw new ConflictException("Ya existe un usuario activo con ldap_uid=" + request.ldapUid());
        }
        UserEntity entity = userMapper.toEntity(request);
        entity = userRepository.save(entity);
        return userMapper.toDto(entity);
    }

    @Override
    public UserEntity ensureLocalByLdap(String ldapUid, String firstName, String lastName, String email) {
        return userRepository.findByLdapUidAndDeletedAtIsNull(ldapUid)
                .orElseGet(() -> {
                    UserEntity e = new UserEntity();
                    e.setLdapUid(ldapUid);
                    e.setFirstName(firstName);
                    e.setLastName(lastName);
                    e.setEmail(email);
                    e.setStatus("active");
                    return userRepository.save(e);
                });
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto getById(Long id) {
        UserEntity e = userRepository.findByUserIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado: " + id));
        return userMapper.toDto(e);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDto> listActive() {
        return userRepository.findAllByDeletedAtIsNull()
                .stream().map(userMapper::toDto).toList();
    }

    @Override
    public void softDelete(Long id) {
        UserEntity e = userRepository.findByUserIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado: " + id));
        e.softDelete();
        // no hace falta save explícito por @Transactional si el EntityManager está haciendo flush
    }

    @Override
    public UserDto restore(Long id) {
        UserEntity e = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado (id histórico): " + id));
        e.restore();
        e.setStatus("active");
        return userMapper.toDto(e);
    }

    @Override
    public UserDto updateBasics(Long id, UserDto request) {
        UserEntity e = userRepository.findByUserIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado: " + id));
        // ldapUid NO se modifica aquí
        e.setFirstName(request.firstName());
        e.setLastName(request.lastName());
        e.setEmail(request.email());
        if (request.status() != null) e.setStatus(request.status());
        return userMapper.toDto(e);
    }
}
