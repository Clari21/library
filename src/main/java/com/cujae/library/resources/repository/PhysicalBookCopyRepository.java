package com.cujae.library.resources.repository;

import com.cujae.library.resources.domain.PhysicalBookCopy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhysicalBookCopyRepository extends JpaRepository<PhysicalBookCopy, Long> {}

