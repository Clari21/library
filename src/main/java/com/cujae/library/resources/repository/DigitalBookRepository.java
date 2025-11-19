package com.cujae.library.resources.repository;

import com.cujae.library.resources.domain.DigitalBook;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DigitalBookRepository extends JpaRepository<DigitalBook, Long> {}

