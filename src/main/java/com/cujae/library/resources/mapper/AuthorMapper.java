package com.cujae.library.resources.mapper;

import com.cujae.library.resources.domain.Author;
import com.cujae.library.resources.dto.AuthorDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
  AuthorDto toDto(Author entity);
}

