package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.Author;
import com.cujae.library.resources.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {
  private final AuthorRepository repository;

  @Override
  public Optional<Author> findById(Long id) { return repository.findById(id); }

  @Override
  public boolean existsById(Long id) { return repository.existsById(id); }

  @Override
  public Author save(Author entity) { return repository.save(entity); }
}

