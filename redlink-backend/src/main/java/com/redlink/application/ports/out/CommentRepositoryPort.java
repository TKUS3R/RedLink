package com.redlink.application.ports.out;

import com.redlink.model.interaction.Comment;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CommentRepositoryPort {
    Optional<Comment> findById(UUID id);
    List<Comment> findByPostId(UUID postId);
    Comment save(Comment comment);
}
