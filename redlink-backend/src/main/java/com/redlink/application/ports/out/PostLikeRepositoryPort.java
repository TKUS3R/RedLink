package com.redlink.application.ports.out;

import java.util.Optional;
import java.util.UUID;

public interface PostLikeRepositoryPort {
    boolean existsByUserIdAndPostId(UUID userId, UUID postId);
    UUID saveLike(UUID userId, UUID postId);
    void deleteByUserIdAndPostId(UUID userId, UUID postId);
    Optional<UUID> findLikeId(UUID userId, UUID postId);
}
