package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.PhysicalBookCopy;

import java.util.Optional;

public interface PhysicalBookCopyService {
  Optional<PhysicalBookCopy> findById(Long id);
  boolean existsById(Long id);
  PhysicalBookCopy save(PhysicalBookCopy entity);
}

