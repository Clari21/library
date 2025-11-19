package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.PhysicalBook;

import java.util.Optional;

public interface PhysicalBookService {
  Optional<PhysicalBook> findById(Long id);
  boolean existsById(Long id);
  PhysicalBook save(PhysicalBook entity);
}

