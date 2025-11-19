package com.cujae.library.resources.controller;

import com.cujae.library.resources.domain.Keyword;
import com.cujae.library.resources.service.KeywordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/resources/keywords")
@RequiredArgsConstructor
public class KeywordController {
  private final KeywordService service;

  @PostMapping
  public ResponseEntity<Keyword> create(@RequestBody Keyword keyword) {
    Keyword saved = service.save(keyword);
    return ResponseEntity.created(URI.create("/api/resources/keywords/" + saved.getKeywordId())).body(saved);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Keyword> get(@PathVariable Long id) {
    Optional<Keyword> k = service.findById(id);
    return k.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  @GetMapping("/{id}/exists")
  public boolean exists(@PathVariable Long id) { return service.existsById(id); }
}

