package com.cujae.library.resources.controller;

import com.cujae.library.resources.domain.PhysicalMagazineCopy;
import com.cujae.library.resources.service.PhysicalMagazineCopyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/resources/physical-magazine-copies")
@RequiredArgsConstructor
public class PhysicalMagazineCopyController {
  private final PhysicalMagazineCopyService service;

  @PostMapping
  public ResponseEntity<PhysicalMagazineCopy> create(@RequestBody PhysicalMagazineCopy entity) {
    PhysicalMagazineCopy saved = service.save(entity);
    return ResponseEntity.created(URI.create("/api/resources/physical-magazine-copies/" + saved.getCopyId())).body(saved);
  }

  @GetMapping("/{id}")
  public ResponseEntity<PhysicalMagazineCopy> get(@PathVariable Long id) {
    Optional<PhysicalMagazineCopy> e = service.findById(id);
    return e.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/{id}/exists")
  public boolean exists(@PathVariable Long id) { return service.existsById(id); }
}

