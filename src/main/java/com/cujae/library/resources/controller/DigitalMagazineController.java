package com.cujae.library.resources.controller;

import com.cujae.library.resources.domain.DigitalMagazine;
import com.cujae.library.resources.service.DigitalMagazineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/resources/digital-magazines")
@RequiredArgsConstructor
public class DigitalMagazineController {
  private final DigitalMagazineService service;

  @PostMapping
  public ResponseEntity<DigitalMagazine> create(@RequestBody DigitalMagazine entity) {
    DigitalMagazine saved = service.save(entity);
    return ResponseEntity.created(URI.create("/api/resources/digital-magazines/" + saved.getDigitalMagazineId())).body(saved);
  }

  @GetMapping("/{id}")
  public ResponseEntity<DigitalMagazine> get(@PathVariable Long id) {
    Optional<DigitalMagazine> e = service.findById(id);
    return e.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/{id}/exists")
  public boolean exists(@PathVariable Long id) { return service.existsById(id); }
}

