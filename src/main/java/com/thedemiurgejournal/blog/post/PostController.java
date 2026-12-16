package com.thedemiurgejournal.blog.post;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/posts")
public class PostController {
  private final PostService postService;

  public PostController(PostService postService) {
    this.postService = postService;
  }

  @GetMapping()
  public List<Post> getAllPosts(@RequestParam(required = false) String keyword) {
    if (keyword == null || keyword.isBlank()) {
      return this.postService.getAllPosts();
    }

    return this.postService.getPostsByKeyword(keyword);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Post> getPostById(@PathVariable Long id) {
    return ResponseEntity.of(postService.getPostById(id));
  }

  @GetMapping("/count")
  public Number getPostsCount() {
    return this.postService.getPostCount();
  }

}
