package com.redlink.application.ports.out;

import com.redlink.model.post.Post;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PostRepositoryPort {
    Optional<Post> findById(UUID id);
    List<Post> findLatest(int limit);
    Post save(Post post);
}
