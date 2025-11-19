package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.PhysicalMagazineCopy;

import java.util.Optional;

public interface PhysicalMagazineCopyService {
  Optional<PhysicalMagazineCopy> findById(Long id);
  boolean existsById(Long id);
  PhysicalMagazineCopy save(PhysicalMagazineCopy entity);
}

