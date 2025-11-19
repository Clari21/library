package com.cujae.library.security.controller;

import com.cujae.library.security.dto.UserDto;
import com.cujae.library.security.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/security/users")
public class UserController {

  private final UserService userService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public UserDto create(@RequestBody UserDto request) {
    return userService.create(request);
  }

  @GetMapping("/{id}")
  public UserDto getById(@PathVariable Long id) {
    return userService.getById(id);
  }

  @GetMapping
  public List<UserDto> list() {
    return userService.listActive();
  }

  @PatchMapping("/{id}")
  public UserDto update(@PathVariable Long id, @RequestBody UserDto request) {
    return userService.updateBasics(id, request);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void softDelete(@PathVariable Long id) {
    userService.softDelete(id);
  }

  @PostMapping("/{id}/restore")
  public UserDto restore(@PathVariable Long id) {
    return userService.restore(id);
  }
}
