package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.DigitalBook;

import java.util.Optional;

public interface DigitalBookService {
  Optional<DigitalBook> findById(Long id);
  boolean existsById(Long id);
  DigitalBook save(DigitalBook entity);
}

