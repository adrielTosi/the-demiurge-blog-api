package com.thedemiurgejournal.blog.post;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, UUID> {

  List<Post> findByTitleContainingIgnoreCase(String keyword);

  List<Post> findByTitle(String title);
}
