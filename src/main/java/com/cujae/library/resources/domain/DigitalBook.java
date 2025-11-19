package com.cujae.library.resources.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "digital_book", schema = "resources")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(of = "digitalBookId")
public class DigitalBook {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "digital_book_id")
  private Long digitalBookId;

  @OneToOne
  @JoinColumn(name = "document_id", nullable = false, unique = true)
  private Document document;

  @Column(name = "file_url")
  private String fileUrl;
}

