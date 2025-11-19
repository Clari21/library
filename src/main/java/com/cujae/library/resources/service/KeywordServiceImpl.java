package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.Keyword;
import com.cujae.library.resources.repository.KeywordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class KeywordServiceImpl implements KeywordService {
  private final KeywordRepository repository;

  @Override
  public Optional<Keyword> findById(Long id) { return repository.findById(id); }

  @Override
  public boolean existsById(Long id) { return repository.existsById(id); }

  @Override
  public Keyword save(Keyword entity) { return repository.save(entity); }
}

