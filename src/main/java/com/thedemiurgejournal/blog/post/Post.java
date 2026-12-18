package com.thedemiurgejournal.blog.post;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "posts")
public class Post {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(nullable = false)
  private String title;

  @Column(nullable = false, columnDefinition = "text")
  private String content;

  @Version
  @Column(nullable = false)
  private Long version;

  protected Post() {
  }

  public Post(String title, String content) {
    this.title = title;
    this.content = content;
  }

  public UUID getId() {
    return id;
  }

  public String getTitle() {
    return title;
  }

  public String getContent() {
    return content;
  }

  public void updatePost(String title, String content) {
    this.title = title;
    this.content = content;
  }

  public Long getVersion() {
    return version;
  }
}