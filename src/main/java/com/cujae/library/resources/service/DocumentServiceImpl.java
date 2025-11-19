package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.Document;
import com.cujae.library.resources.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {

  private final DocumentRepository repository;

  @Override
  public Optional<Document> findById(Long id) {
    return repository.findById(id);
  }

  @Override
  public boolean existsById(Long id) {
    return repository.existsById(id);
  }

  @Override
  public Document save(Document entity) {
    return repository.save(entity);
  }
}

