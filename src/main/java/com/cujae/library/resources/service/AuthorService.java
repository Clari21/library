package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.Author;

import java.util.Optional;

public interface AuthorService {
  Optional<Author> findById(Long id);
  boolean existsById(Long id);
  Author save(Author entity);
}

