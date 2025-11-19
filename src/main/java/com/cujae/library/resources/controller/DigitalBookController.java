package com.cujae.library.resources.controller;

import com.cujae.library.resources.domain.DigitalBook;
import com.cujae.library.resources.service.DigitalBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/resources/digital-books")
@RequiredArgsConstructor
public class DigitalBookController {
  private final DigitalBookService service;

  @PostMapping
  public ResponseEntity<DigitalBook> create(@RequestBody DigitalBook entity) {
    DigitalBook saved = service.save(entity);
    return ResponseEntity.created(URI.create("/api/resources/digital-books/" + saved.getDigitalBookId())).body(saved);
  }

  @GetMapping("/{id}")
  public ResponseEntity<DigitalBook> get(@PathVariable Long id) {
    Optional<DigitalBook> e = service.findById(id);
    return e.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/{id}/exists")
  public boolean exists(@PathVariable Long id) { return service.existsById(id); }
}

