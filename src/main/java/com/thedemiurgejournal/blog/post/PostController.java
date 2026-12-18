package com.thedemiurgejournal.blog.post;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thedemiurgejournal.blog.post.dto.CreatePostRequest;
import com.thedemiurgejournal.blog.post.dto.PostResponse;
import com.thedemiurgejournal.blog.post.dto.UpdatePostRequest;

import jakarta.validation.Valid;

import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestAttribute;

@RestController
@RequestMapping("/api/posts")
public class PostController {
  private final PostService postService;

  public PostController(PostService postService) {
    this.postService = postService;
  }

  @GetMapping()
  public List<PostResponse> getAllPosts(@RequestParam(required = false) String keyword,
      @RequestParam(required = false) String title) {
    List<Post> posts = postService.getPosts(title, keyword);

    return posts.stream()
        .map(PostResponse::from)
        .toList();
  }

  @GetMapping("/{id}")
  public PostResponse getPostById(@PathVariable UUID id) {
    Post post = postService.getPostById(id);
    return PostResponse.from(post);
  }

  @GetMapping("/count")
  public Long getPostsCount() {
    return postService.getPostCount();
  }

  @PostMapping
  public ResponseEntity<PostResponse> createPost(@Valid @RequestBody CreatePostRequest request) {
    Post post = postService.createPost(request.title(), request.content());

    return ResponseEntity
        .created(URI.create("/api/posts/" + post.getId()))
        .body(PostResponse.from(post));
  }

  @PutMapping("/{id}")
  public PostResponse updatePost(@PathVariable UUID id, @Valid @RequestBody UpdatePostRequest request) {
    Post post = postService.updatePost(id, request.title(), request.content());

    return PostResponse.from(post);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deletePost(@PathVariable UUID id) {
    postService.deletePost(id);

    return ResponseEntity.noContent().build();
  }
}
