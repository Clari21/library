package com.cujae.library.resources.controller;

import com.cujae.library.resources.domain.Document;
import com.cujae.library.resources.service.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/resources/documents")
@RequiredArgsConstructor
public class DocumentController {

  private final DocumentService service;

  @PreAuthorize("hasRole('LIBRARIAN') or hasAuthority('ROLE_LIBRARIAN')")
  @PostMapping
  public ResponseEntity<Document> create(@RequestBody Document document) {
    Document saved = service.save(document);
    return ResponseEntity.created(URI.create("/api/resources/documents/" + saved.getDocumentId())).body(saved);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Document> get(@PathVariable Long id) {
    Optional<Document> doc = service.findById(id);
    return doc.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/{id}/exists")
  public boolean exists(@PathVariable Long id) {
    return service.existsById(id);
  }
}

