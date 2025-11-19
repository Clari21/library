package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.Document;

import java.util.Optional;

public interface DocumentService {
  Optional<Document> findById(Long id);
  boolean existsById(Long id);
  Document save(Document entity);
}

