package com.thedemiurgejournal.blog.post;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

@Repository
public class PostRepository {
  private List<Post> posts;

  private PostRepository() {
    this.posts = List.of(
        new Post(
            1L,
            "Planetary Talismans",
            "An introduction to planetary magick."),
        new Post(
            2L,
            "The Symbolism of Mercury",
            "An exploration of Mercury's symbolism."),
        new Post(
            3L,
            "Hermetic Philosophy",
            "An introduction to Hermetic principles."));
  }

  public List<Post> findAll() {
    return this.posts;
  }

  public Number findAllCount() {
    return this.posts.size();
  }

  public List<Post> findByKeyword(String keyword) {
    String lowercaseKeyword = keyword.toLowerCase();
    return this.posts.stream().filter(post -> post.title().toLowerCase().contains(lowercaseKeyword)).toList();
  }

  public Optional<Post> findById(Long id) {
    return this.posts.stream().filter(post -> post.id().equals(id)).findFirst();
  }
}
