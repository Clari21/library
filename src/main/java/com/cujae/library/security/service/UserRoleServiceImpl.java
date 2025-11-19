package com.cujae.library.security.service;
import com.cujae.library.security.dto.AssignRoleRequest;
import com.cujae.library.security.dto.UserRoleDto;
import com.cujae.library.security.domain.RoleEntity;
import com.cujae.library.security.domain.UserEntity;
import com.cujae.library.security.domain.UserRoleEntity;
import com.cujae.library.security.exception.ConflictException;
import com.cujae.library.security.exception.NotFoundException;
import com.cujae.library.security.mapper.UserRoleMapper;
import com.cujae.library.security.repository.RoleRepository;
import com.cujae.library.security.repository.UserRepository;
import com.cujae.library.security.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserRoleServiceImpl implements UserRoleService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final UserRoleMapper mapper;

    @Override
    public UserRoleDto assign(Long userId, AssignRoleRequest req) {
        UserEntity user = userRepository.findByUserIdAndDeletedAtIsNull(userId)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado: " + userId));
        RoleEntity role = roleRepository.findById(req.roleId())
                .orElseThrow(() -> new NotFoundException("Rol no encontrado: " + req.roleId()));
        if (role.isDeleted() || !"active".equalsIgnoreCase(role.getStatus())) {
            throw new ConflictException("Rol no está activo");
        }
        // ¿ya existe asignación activa?
        if (userRoleRepository.existsByUserAndRoleAndDeletedAtIsNull(user, role)) {
            throw new ConflictException("El usuario ya tiene ese rol");
        }
        // ¿existió en el pasado? (borrado lógico) → reactivar
        var maybeOld = userRoleRepository.findAll().stream()
                .filter(ur -> ur.getUser().getUserId().equals(user.getUserId())
                        && ur.getRole().getRoleId().equals(role.getRoleId())
                        && ur.isDeleted())
                .findFirst();

        UserRoleEntity ur;
        if (maybeOld.isPresent()) {
            ur = maybeOld.get();
            ur.restore();
            ur.setActive(true);
        } else {
            ur = new UserRoleEntity();
            ur.setUser(user);
            ur.setRole(role);
            ur.setActive(true);
        }
        if (req.assignedByUserId() != null) {
            userRepository.findByUserIdAndDeletedAtIsNull(req.assignedByUserId())
                    .ifPresent(ur::setAssignedBy);
        }
        ur = userRoleRepository.save(ur);
        return mapper.toDto(ur);
    }

    @Override
    public void revoke(Long userId, Long roleId) {
        UserEntity user = userRepository.findByUserIdAndDeletedAtIsNull(userId)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado: " + userId));
        RoleEntity role = roleRepository.findById(roleId)
                .orElseThrow(() -> new NotFoundException("Rol no encontrado: " + roleId));
        UserRoleEntity ur = userRoleRepository.findByUserAndRoleAndDeletedAtIsNull(user, role)
                .orElseThrow(() -> new NotFoundException("Asignación no encontrada"));
        ur.softDelete();
    }

    @Override
    public UserRoleDto setActive(Long userId, Long roleId, boolean active) {
        UserEntity user = userRepository.findByUserIdAndDeletedAtIsNull(userId)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado: " + userId));
        RoleEntity role = roleRepository.findById(roleId)
                .orElseThrow(() -> new NotFoundException("Rol no encontrado: " + roleId));
        UserRoleEntity ur = userRoleRepository.findByUserAndRoleAndDeletedAtIsNull(user, role)
                .orElseThrow(() -> new NotFoundException("Asignación no encontrada"));
        ur.setActive(active);
        return mapper.toDto(ur);
    }

    @Override @Transactional(readOnly = true)
    public List<UserRoleDto> listByUser(Long userId) {
        UserEntity user = userRepository.findByUserIdAndDeletedAtIsNull(userId)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado: " + userId));
        return userRoleRepository.findActiveAssignmentsByUser(user).stream()
                .map(mapper::toDto).toList();
    }

    @Override @Transactional(readOnly = true)
    public List<UserRoleDto> listByRole(Long roleId) {
        RoleEntity role = roleRepository.findById(roleId)
                .orElseThrow(() -> new NotFoundException("Rol no encontrado: " + roleId));
        return userRoleRepository.findActiveAssignmentsByRole(role).stream()
                .map(mapper::toDto).toList();
    }
}