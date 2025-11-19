package com.cujae.library.resources.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "physical_book", schema = "resources")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(of = "physicalBookId")
public class PhysicalBook {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "physical_book_id")
  private Long physicalBookId;

  @OneToOne
  @JoinColumn(name = "document_id", nullable = false, unique = true)
  private Document document;

  @Column(name = "isbn", length = 20)
  private String isbn;
}

