package com.thedemiurgejournal.blog.post.exceptions;

import java.util.UUID;

public class PostNotFoundException extends RuntimeException {

  public PostNotFoundException(UUID id) {
    super("Post with ID " + id + " was not found");
  }
}
