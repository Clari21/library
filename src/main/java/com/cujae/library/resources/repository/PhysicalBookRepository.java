package com.cujae.library.resources.repository;

import com.cujae.library.resources.domain.PhysicalBook;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhysicalBookRepository extends JpaRepository<PhysicalBook, Long> {}

