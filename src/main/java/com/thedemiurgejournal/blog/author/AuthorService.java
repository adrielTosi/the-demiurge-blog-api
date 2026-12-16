package com.thedemiurgejournal.blog.author;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class AuthorService {
  private final AuthorRepository authorRepository;

  public AuthorService(AuthorRepository authorRepository) {
    this.authorRepository = authorRepository;
  }

  public List<Author> getAllAuthors() {
    return this.authorRepository.findAll();
  }

}
