package com.cujae.library.resources.controller;

import com.cujae.library.resources.domain.Author;
import com.cujae.library.resources.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/resources/authors")
@RequiredArgsConstructor
public class AuthorController {
  private final AuthorService service;

  @PostMapping
  public ResponseEntity<Author> create(@RequestBody Author author) {
    Author saved = service.save(author);
    return ResponseEntity.created(URI.create("/api/resources/authors/" + saved.getAuthorId())).body(saved);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Author> get(@PathVariable Long id) {
    Optional<Author> a = service.findById(id);
    return a.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/{id}/exists")
  public boolean exists(@PathVariable Long id) { return service.existsById(id); }
}

