package com.cujae.library.resources.controller;

import com.cujae.library.resources.domain.PhysicalMagazine;
import com.cujae.library.resources.service.PhysicalMagazineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/resources/physical-magazines")
@RequiredArgsConstructor
public class PhysicalMagazineController {
  private final PhysicalMagazineService service;

  @PostMapping
  public ResponseEntity<PhysicalMagazine> create(@RequestBody PhysicalMagazine entity) {
    PhysicalMagazine saved = service.save(entity);
    return ResponseEntity.created(URI.create("/api/resources/physical-magazines/" + saved.getPhysicalMagazineId())).body(saved);
  }

  @GetMapping("/{id}")
  public ResponseEntity<PhysicalMagazine> get(@PathVariable Long id) {
    Optional<PhysicalMagazine> e = service.findById(id);
    return e.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/{id}/exists")
  public boolean exists(@PathVariable Long id) { return service.existsById(id); }
}

