package com.cujae.library.resources.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "author", schema = "resources")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(of = "authorId")
public class Author {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "author_id")
  private Long authorId;

  @Column(name = "first_name", length = 100, nullable = false)
  private String firstName;

  @Column(name = "last_name", length = 100, nullable = false)
  private String lastName;

  @Column(name = "biography")
  private String biography;

  @Column(name = "status", length = 20, nullable = false)
  @Builder.Default
  private String status = "active";
}

