package com.cujae.library.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.cujae.library.security.domain.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    // Búsqueda del usuario "vivo" (no soft-deleted)
    Optional<UserEntity> findByLdapUidAndDeletedAtIsNull(String ldapUid);

    boolean existsByLdapUidAndDeletedAtIsNull(String ldapUid);

    // Consultas de apoyo
    List<UserEntity> findAllByDeletedAtIsNull();

    Optional<UserEntity> findByLdapUidIgnoreCaseAndDeletedAtIsNull(String ldapUid);

    Optional<UserEntity> findByUserIdAndDeletedAtIsNull(Long id);


}

