package com.cujae.library.security.service;

import com.cujae.library.security.dto.RoleCreateRequest;
import com.cujae.library.security.dto.RoleDto;

import java.util.List;

public interface RoleService {
  RoleDto create(RoleCreateRequest req);
  RoleDto getById(Long id);
  List<RoleDto> listActive();
  RoleDto update(Long id, RoleDto dto);
  void softDelete(Long id);
  RoleDto restore(Long id);
}