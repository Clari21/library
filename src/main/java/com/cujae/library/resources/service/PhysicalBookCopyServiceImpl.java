package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.PhysicalBookCopy;
import com.cujae.library.resources.repository.PhysicalBookCopyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PhysicalBookCopyServiceImpl implements PhysicalBookCopyService {
  private final PhysicalBookCopyRepository repository;

  @Override
  public Optional<PhysicalBookCopy> findById(Long id) { return repository.findById(id); }

  @Override
  public boolean existsById(Long id) { return repository.existsById(id); }

  @Override
  public PhysicalBookCopy save(PhysicalBookCopy entity) { return repository.save(entity); }
}

