package com.cujae.library.security.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter @Setter
@Table(name = "roles", schema = "security")
public class RoleEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "role_id")
  private Long roleId;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "description")
  private String description;

  @Column(name = "status", nullable = false)
  private String status = "active";

  @Column(name = "created_at", nullable = false)
  private Instant createdAt;

  @Column(name = "updated_at", nullable = false)
  private Instant updatedAt;

  @Column(name = "deleted_at")
  private Instant deletedAt;

  @PrePersist
  void prePersist() {
    Instant now = Instant.now();
    this.createdAt = now;
    this.updatedAt = now;
    if (this.status == null) this.status = "active";
  }

  @PreUpdate
  void preUpdate() { this.updatedAt = Instant.now(); }

  public boolean isDeleted() { return deletedAt != null; }
  public void softDelete() { this.deletedAt = Instant.now(); }
  public void restore() { this.deletedAt = null; }

  // getters/setters...
}
