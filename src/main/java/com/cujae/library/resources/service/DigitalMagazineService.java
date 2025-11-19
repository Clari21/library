package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.DigitalMagazine;

import java.util.Optional;

public interface DigitalMagazineService {
  Optional<DigitalMagazine> findById(Long id);
  boolean existsById(Long id);
  DigitalMagazine save(DigitalMagazine entity);
}

