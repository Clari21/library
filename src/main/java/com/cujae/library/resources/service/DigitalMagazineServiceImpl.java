package com.cujae.library.resources.service;

import com.cujae.library.resources.domain.DigitalMagazine;
import com.cujae.library.resources.repository.DigitalMagazineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DigitalMagazineServiceImpl implements DigitalMagazineService {
  private final DigitalMagazineRepository repository;

  @Override
  public Optional<DigitalMagazine> findById(Long id) { return repository.findById(id); }

  @Override
  public boolean existsById(Long id) { return repository.existsById(id); }

  @Override
  public DigitalMagazine save(DigitalMagazine entity) { return repository.save(entity); }
}

