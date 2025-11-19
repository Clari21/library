package com.cujae.library.resources.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "physical_magazine", schema = "resources")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(of = "physicalMagazineId")
public class PhysicalMagazine {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "physical_magazine_id")
  private Long physicalMagazineId;

  @OneToOne
  @JoinColumn(name = "document_id", nullable = false, unique = true)
  private Document document;

  @Column(name = "issn", length = 20)
  private String issn;
}

