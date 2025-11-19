package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.Keyword;

import java.util.Optional;

public interface KeywordService {
  Optional<Keyword> findById(Long id);
  boolean existsById(Long id);
  Keyword save(Keyword entity);
}

