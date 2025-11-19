package com.cujae.library.resources.repository;

import com.cujae.library.resources.domain.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {}

