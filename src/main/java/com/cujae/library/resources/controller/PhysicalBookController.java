package com.cujae.library.resources.controller;

import com.cujae.library.resources.domain.PhysicalBook;
import com.cujae.library.resources.service.PhysicalBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/resources/physical-books")
@RequiredArgsConstructor
public class PhysicalBookController {
  private final PhysicalBookService service;

  @PostMapping
  public ResponseEntity<PhysicalBook> create(@RequestBody PhysicalBook entity) {
    PhysicalBook saved = service.save(entity);
    return ResponseEntity.created(URI.create("/api/resources/physical-books/" + saved.getPhysicalBookId())).body(saved);
  }

  @GetMapping("/{id}")
  public ResponseEntity<PhysicalBook> get(@PathVariable Long id) {
    Optional<PhysicalBook> e = service.findById(id);
    return e.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/{id}/exists")
  public boolean exists(@PathVariable Long id) { return service.existsById(id); }
}

