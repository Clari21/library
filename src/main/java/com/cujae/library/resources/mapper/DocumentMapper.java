package com.cujae.library.resources.mapper;

import com.cujae.library.resources.domain.Document;
import com.cujae.library.resources.dto.DocumentDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DocumentMapper {
  DocumentDto toDto(Document entity);
}

