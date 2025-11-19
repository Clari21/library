package com.cujae.library.security.mapper;

import com.cujae.library.security.dto.UserRoleDto;
import com.cujae.library.security.domain.UserRoleEntity;
import org.mapstruct.*;

@Mapper(config = MapStructConfig.class)
public interface UserRoleMapper {

    @Mapping(target = "userId", source = "user.userId")
    @Mapping(target = "roleId", source = "role.roleId")
    @Mapping(target = "roleName", source = "role.name")
    @Mapping(target = "assignedBy", source = "assignedBy.userId")
    UserRoleDto toDto(UserRoleEntity e);
}