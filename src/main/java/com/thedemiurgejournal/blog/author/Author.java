package com.thedemiurgejournal.blog.author;

public record Author(
    Long id,
    String name,
    String email,
    String role) {
}
