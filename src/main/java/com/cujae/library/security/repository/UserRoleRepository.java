package com.cujae.library.security.repository;

import com.cujae.library.security.domain.RoleEntity;
import com.cujae.library.security.domain.UserEntity;
import com.cujae.library.security.domain.UserRoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRoleRepository extends JpaRepository<UserRoleEntity, Long> {

    // Existe asignación activa (no soft-deleted) entre user y role
    boolean existsByUserAndRoleAndDeletedAtIsNull(UserEntity user, RoleEntity role);

    // Trae la asignación activa concreta (útil para revocar o desactivar)
    Optional<UserRoleEntity> findByUserAndRoleAndDeletedAtIsNull(UserEntity user, RoleEntity role);

    // Roles activos de un usuario (filtra user_roles y roles "vivos")
    @Query("""
    select ur from UserRoleEntity ur
      join ur.role r
     where ur.user = :user
       and ur.deletedAt is null
       and ur.active = true
       and r.deletedAt is null
       and r.status = 'active'
  """)
    List<UserRoleEntity> findActiveAssignmentsByUser(UserEntity user);

    // Usuarios activos por rol
    @Query("""
    select ur from UserRoleEntity ur
      join ur.user u
     where ur.role = :role
       and ur.deletedAt is null
       and ur.active = true
       and u.deletedAt is null
       and u.status = 'active'
  """)
    List<UserRoleEntity> findActiveAssignmentsByRole(RoleEntity role);
}
