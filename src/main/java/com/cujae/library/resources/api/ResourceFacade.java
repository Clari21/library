package com.cujae.library.resources.api;

import com.cujae.library.resources.dto.DocumentDto;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;

public interface ResourceFacade {
  Optional<DocumentDto> findActiveById(Long documentId);
  boolean existsActive(Long documentId);
  boolean isLoanable(Long documentId);
  Map<Long, DocumentDto> findByIds(Collection<Long> ids);
}

