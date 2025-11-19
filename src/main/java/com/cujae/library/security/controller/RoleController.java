package com.cujae.library.security.controller;

import com.cujae.library.security.dto.RoleCreateRequest;
import com.cujae.library.security.dto.RoleDto;
import com.cujae.library.security.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/security/roles")
public class RoleController {

  private final RoleService roleService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public RoleDto create(@RequestBody RoleCreateRequest req) { return roleService.create(req); }

  @GetMapping
  public List<RoleDto> list() { return roleService.listActive(); }

  @GetMapping("/{id}")
  public RoleDto getById(@PathVariable Long id) { return roleService.getById(id); }

  @PatchMapping("/{id}")
  public RoleDto update(@PathVariable Long id, @RequestBody RoleDto dto) {
    return roleService.update(id, dto);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void softDelete(@PathVariable Long id) { roleService.softDelete(id); }

  @PostMapping("/{id}/restore")
  public RoleDto restore(@PathVariable Long id) { return roleService.restore(id); }
}