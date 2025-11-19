package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.PhysicalMagazine;

import java.util.Optional;

public interface PhysicalMagazineService {
  Optional<PhysicalMagazine> findById(Long id);
  boolean existsById(Long id);
  PhysicalMagazine save(PhysicalMagazine entity);
}

