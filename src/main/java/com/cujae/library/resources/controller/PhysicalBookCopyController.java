package com.cujae.library.resources.controller;

import com.cujae.library.resources.domain.PhysicalBookCopy;
import com.cujae.library.resources.service.PhysicalBookCopyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/resources/physical-book-copies")
@RequiredArgsConstructor
public class PhysicalBookCopyController {
  private final PhysicalBookCopyService service;

  @PostMapping
  public ResponseEntity<PhysicalBookCopy> create(@RequestBody PhysicalBookCopy entity) {
    PhysicalBookCopy saved = service.save(entity);
    return ResponseEntity.created(URI.create("/api/resources/physical-book-copies/" + saved.getCopyId())).body(saved);
  }

  @GetMapping("/{id}")
  public ResponseEntity<PhysicalBookCopy> get(@PathVariable Long id) {
    Optional<PhysicalBookCopy> e = service.findById(id);
    return e.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/{id}/exists")
  public boolean exists(@PathVariable Long id) { return service.existsById(id); }
}

