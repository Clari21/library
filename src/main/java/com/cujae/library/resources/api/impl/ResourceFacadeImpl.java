package com.cujae.library.resources.api.impl;

import com.cujae.library.resources.api.ResourceFacade;
import com.cujae.library.resources.dto.DocumentDto;
import com.cujae.library.resources.mapper.DocumentMapper;
import com.cujae.library.resources.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
class ResourceFacadeImpl implements ResourceFacade {
  private final DocumentRepository docRepo;
  private final DocumentMapper mapper;

  @Override
  public Optional<DocumentDto> findActiveById(Long id) {
    return docRepo.findById(id)
        .filter(d -> !"deleted".equalsIgnoreCase(d.getStatus()))
        .map(mapper::toDto);
  }

  @Override
  public boolean existsActive(Long id) {
    return docRepo.findById(id)
        .filter(d -> "active".equalsIgnoreCase(d.getStatus()))
        .isPresent();
  }

  @Override
  public boolean isLoanable(Long id) {
    return docRepo.findById(id)
        .filter(d -> "active".equalsIgnoreCase(d.getStatus()))
        .filter(d -> "book".equalsIgnoreCase(d.getDocumentType())) // simple policy
        .isPresent();
  }

  @Override
  public Map<Long, DocumentDto> findByIds(Collection<Long> ids) {
    if (ids == null || ids.isEmpty()) return Map.of();
    return docRepo.findAllById(ids).stream()
        .filter(d -> !"deleted".equalsIgnoreCase(d.getStatus()))
        .map(e -> Map.entry(e.getDocumentId(), mapper.toDto(e)))
        .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
  }
}

