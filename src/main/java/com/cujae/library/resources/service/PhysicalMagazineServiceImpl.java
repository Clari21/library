package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.PhysicalMagazine;
import com.cujae.library.resources.repository.PhysicalMagazineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PhysicalMagazineServiceImpl implements PhysicalMagazineService {
  private final PhysicalMagazineRepository repository;

  @Override
  public Optional<PhysicalMagazine> findById(Long id) { return repository.findById(id); }

  @Override
  public boolean existsById(Long id) { return repository.existsById(id); }

  @Override
  public PhysicalMagazine save(PhysicalMagazine entity) { return repository.save(entity); }
}

