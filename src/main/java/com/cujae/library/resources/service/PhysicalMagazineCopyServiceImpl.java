package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.PhysicalMagazineCopy;
import com.cujae.library.resources.repository.PhysicalMagazineCopyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PhysicalMagazineCopyServiceImpl implements PhysicalMagazineCopyService {
  private final PhysicalMagazineCopyRepository repository;

  @Override
  public Optional<PhysicalMagazineCopy> findById(Long id) { return repository.findById(id); }

  @Override
  public boolean existsById(Long id) { return repository.existsById(id); }

  @Override
  public PhysicalMagazineCopy save(PhysicalMagazineCopy entity) { return repository.save(entity); }
}

