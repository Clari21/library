package com.cujae.library.resources.mapper;

import com.cujae.library.resources.domain.Keyword;
import com.cujae.library.resources.dto.KeywordDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface KeywordMapper {
  KeywordDto toDto(Keyword entity);
}

