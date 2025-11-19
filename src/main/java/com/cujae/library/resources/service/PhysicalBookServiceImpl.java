package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.PhysicalBook;
import com.cujae.library.resources.repository.PhysicalBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PhysicalBookServiceImpl implements PhysicalBookService {
  private final PhysicalBookRepository repository;

  @Override
  public Optional<PhysicalBook> findById(Long id) { return repository.findById(id); }

  @Override
  public boolean existsById(Long id) { return repository.existsById(id); }

  @Override
  public PhysicalBook save(PhysicalBook entity) { return repository.save(entity); }
}

