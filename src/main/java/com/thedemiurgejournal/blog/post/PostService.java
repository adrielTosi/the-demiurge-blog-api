package com.thedemiurgejournal.blog.post;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class PostService {
  private final PostRepository postRepository;

  public PostService(PostRepository postRepository) {
    this.postRepository = postRepository;
  }

  public List<Post> getAllPosts() {
    return this.postRepository.findAll();
  }

  public Number getPostCount() {
    return this.postRepository.findAllCount();
  }

  public List<Post> getPostsByKeyword(String keyword) {
    return this.postRepository.findByKeyword(keyword);
  }

  public Optional<Post> getPostById(Long id) {
    return this.postRepository.findById(id);
  }
}
