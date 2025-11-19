package com.cujae.library.resources.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "physical_magazine_copy", schema = "resources")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(of = "copyId")
public class PhysicalMagazineCopy {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "copy_id")
  private Long copyId;

  @ManyToOne(optional = false)
  @JoinColumn(name = "physical_magazine_id")
  private PhysicalMagazine physicalMagazine;

  @Column(name = "barcode", length = 64, unique = true)
  private String barcode;

  @Column(name = "status", length = 20, nullable = false)
  @Builder.Default
  private String status = "available";
}

