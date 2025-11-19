package com.cujae.library.security.service;

import com.cujae.library.security.dto.RoleCreateRequest;
import com.cujae.library.security.dto.RoleDto;
import com.cujae.library.security.domain.RoleEntity;
import com.cujae.library.security.exception.ConflictException;
import com.cujae.library.security.exception.NotFoundException;
import com.cujae.library.security.mapper.RoleMapper;
import com.cujae.library.security.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleServiceImpl implements RoleService {

  private final RoleRepository roleRepository;
  private final RoleMapper roleMapper;

  @Override
  public RoleDto create(RoleCreateRequest req) {
    if (req.name() == null || req.name().isBlank())
      throw new IllegalArgumentException("name es requerido");
    if (roleRepository.existsByNameAndDeletedAtIsNull(req.name()))
      throw new ConflictException("Rol ya existe: " + req.name());
    RoleEntity e = new RoleEntity();
    e.setName(req.name().trim());
    e.setDescription(req.description());
    e = roleRepository.save(e);
    return roleMapper.toDto(e);
  }

  @Override @Transactional(readOnly = true)
  public RoleDto getById(Long id) {
    RoleEntity e = roleRepository.findByRoleIdAndDeletedAtIsNull(id)
            .orElseThrow(() -> new NotFoundException("Rol no encontrado: " + id));
    return roleMapper.toDto(e);
  }

  @Override @Transactional(readOnly = true)
  public List<RoleDto> listActive() {
    return roleRepository.findAllByDeletedAtIsNull().stream().map(roleMapper::toDto).toList();
  }

  @Override
  public RoleDto update(Long id, RoleDto dto) {
    RoleEntity e = roleRepository.findByRoleIdAndDeletedAtIsNull(id)
            .orElseThrow(() -> new NotFoundException("Rol no encontrado: " + id));
    if (dto.name() != null && !dto.name().equalsIgnoreCase(e.getName())) {
      if (roleRepository.existsByNameAndDeletedAtIsNull(dto.name()))
        throw new ConflictException("Ya existe rol con nombre: " + dto.name());
      e.setName(dto.name());
    }
    if (dto.description() != null) e.setDescription(dto.description());
    if (dto.status() != null) e.setStatus(dto.status());
    return roleMapper.toDto(e);
  }

  @Override
  public void softDelete(Long id) {
    RoleEntity e = roleRepository.findByRoleIdAndDeletedAtIsNull(id)
            .orElseThrow(() -> new NotFoundException("Rol no encontrado: " + id));
    e.softDelete();
  }

  @Override
  public RoleDto restore(Long id) {
    RoleEntity e = roleRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Rol no encontrado (histórico): " + id));
    e.restore();
    e.setStatus("active");
    return roleMapper.toDto(e);
  }
}