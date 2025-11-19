package com.cujae.library.resources.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "document", schema = "resources")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@EqualsAndHashCode(of = "documentId")

public class Document {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "document_id")
  private Long documentId;

  @Column(name = "title", nullable = false, length = 255)
  private String title;

  @Column(name = "document_type", nullable = false, length = 50)
  private String documentType;

  @Column(name = "publisher", length = 150)
  private String publisher;

  @Column(name = "publication_year")
  private Integer publicationYear;

  @Column(name = "language", length = 50)
  private String language;

  @Column(name = "abstract")
  private String abstractText;

  @Column(name = "metadata_json")
  private String metadataJson;

  @Column(name = "status", length = 30, nullable = false)
  @Builder.Default
  private String status = "active";

  @Column(name = "creator_user_id")
  private Long creatorUserId;

  @ManyToMany
  @JoinTable(name = "document_author", schema = "resources",
      joinColumns = @JoinColumn(name = "document_id"),
      inverseJoinColumns = @JoinColumn(name = "author_id"))
  @Builder.Default
  private Set<Author> authors = new LinkedHashSet<>();

  @ManyToMany
  @JoinTable(name = "document_keyword", schema = "resources",
      joinColumns = @JoinColumn(name = "document_id"),
      inverseJoinColumns = @JoinColumn(name = "keyword_id"))
  @Builder.Default
  private Set<Keyword> keywords = new LinkedHashSet<>();
}
