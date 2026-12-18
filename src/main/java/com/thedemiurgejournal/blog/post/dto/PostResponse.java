package com.thedemiurgejournal.blog.post.dto;

import java.util.UUID;

import com.thedemiurgejournal.blog.post.Post;

public record PostResponse(
    UUID id,
    String title,
    String content) {

  public static PostResponse from(Post post) {
    return new PostResponse(
        post.getId(),
        post.getTitle(),
        post.getContent());
  }
}