package com.thedemiurgejournal.blog.author;

import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class AuthorRepository {
  private List<Author> authors;

  private AuthorRepository() {
    this.authors = List.of(
        new Author(1L, "Adriel", "adrielstosi@gmail.com", "ADMIN"),
        new Author(2L, "Avgar", "avgar@gmail.com", "WRITER"),
        new Author(3L, "Ravzydra", "ravsydra@gmail.com", "WRITER"));
  }

  public List<Author> findAll() {
    return this.authors;
  }
}
