package com.cujae.library.security.mapper;

import com.cujae.library.security.dto.RoleDto;
import com.cujae.library.security.domain.RoleEntity;
import org.mapstruct.*;

    @Mapper(config = MapStructConfig.class)
    public interface RoleMapper {
        @Mapping(target = "id", source = "roleId")
        RoleDto toDto(RoleEntity e);

        @InheritInverseConfiguration(name = "toDto")
        @Mapping(target = "createdAt", ignore = true)
        @Mapping(target = "updatedAt", ignore = true)
        @Mapping(target = "deletedAt", ignore = true)
        @Mapping(target = "status", defaultValue = "active")
        RoleEntity toEntity(RoleDto d);
    }

