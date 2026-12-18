package com.thedemiurgejournal.blog.post;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.thedemiurgejournal.blog.post.dto.CreatePostRequest;
import com.thedemiurgejournal.blog.post.exceptions.PostNotFoundException;

@Service
public class PostService {
  private final PostRepository postRepository;

  public PostService(PostRepository postRepository) {
    this.postRepository = postRepository;
  }

  public List<Post> getAllPosts() {
    return this.postRepository.findAll();
  }

  public Long getPostCount() {
    return this.postRepository.count();
  }

  public List<Post> getPosts(String title, String keyword) {
    if (StringUtils.hasText(keyword)) {
      return this.getPostsByKeyword(keyword);
    }

    if (StringUtils.hasText(title)) {
      return this.getPostByTitle(title);
    }

    return this.getAllPosts();
  }

  public List<Post> getPostsByKeyword(String keyword) {
    return this.postRepository.findByTitleContainingIgnoreCase(keyword);
  }

  public Post getPostById(UUID id) {
    return this.postRepository.findById(id).orElseThrow(() -> new PostNotFoundException(id));
  }

  public List<Post> getPostByTitle(String title) {
    return this.postRepository.findByTitle(title);
  }

  @Transactional
  public Post createPost(String title, String content) {
    Post post = new Post(title, content);

    return postRepository.save(post);
  }

  @Transactional
  public Post updatePost(UUID id, String title, String content) {
    Post post = postRepository.findById(id).orElseThrow(() -> new PostNotFoundException(id));

    post.updatePost(title, content);

    return post;
  }

  @Transactional
  public void deletePost(UUID id) {
    Post post = postRepository.findById(id).orElseThrow(() -> new PostNotFoundException(id));

    postRepository.delete(post);
  }
}
