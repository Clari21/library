package com.cujae.library.resources.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "keyword", schema = "resources")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(of = "keywordId")
public class Keyword {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "keyword_id")
  private Long keywordId;

  @Column(name = "name", length = 120, nullable = false, unique = true)
  private String name;

  @Column(name = "status", length = 20, nullable = false)
  @Builder.Default
  private String status = "active";
}

