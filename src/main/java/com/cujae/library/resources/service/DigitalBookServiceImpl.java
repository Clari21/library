package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.DigitalBook;
import com.cujae.library.resources.repository.DigitalBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DigitalBookServiceImpl implements DigitalBookService {
  private final DigitalBookRepository repository;

  @Override
  public Optional<DigitalBook> findById(Long id) { return repository.findById(id); }

  @Override
  public boolean existsById(Long id) { return repository.existsById(id); }

  @Override
  public DigitalBook save(DigitalBook entity) { return repository.save(entity); }
}

