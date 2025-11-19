package com.cujae.library.security.repository;

import com.cujae.library.security.domain.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {

  Optional<RoleEntity> findByNameAndDeletedAtIsNull(String name);

  boolean existsByNameAndDeletedAtIsNull(String name);

  List<RoleEntity> findAllByDeletedAtIsNull();

  Optional<RoleEntity> findByRoleIdAndDeletedAtIsNull(Long id);
}
