package com.cujae.library.security.mapper;

import com.cujae.library.security.dto.UserDto;
import com.cujae.library.security.domain.UserEntity;
import org.mapstruct.*;

@Mapper(config = MapStructConfig.class)
public interface UserMapper {

    @Mapping(target = "id", source = "userId")
    UserDto toDto(UserEntity entity);

    @InheritInverseConfiguration(name = "toDto")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "deletedAt", ignore = true)
    @Mapping(target = "status", defaultValue = "active")
    UserEntity toEntity(UserDto dto);
}
