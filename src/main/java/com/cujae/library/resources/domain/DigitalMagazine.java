package com.cujae.library.resources.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "digital_magazine", schema = "resources")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(of = "digitalMagazineId")
public class DigitalMagazine {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "digital_magazine_id")
  private Long digitalMagazineId;

  @OneToOne
  @JoinColumn(name = "document_id", nullable = false, unique = true)
  private Document document;

  @Column(name = "file_url")
  private String fileUrl;
}

