package com.redlink.application.ports.in;

import java.util.UUID;

public interface InteractionUseCase {
    void like(UUID userId, UUID postId);
    void unlike(UUID userId, UUID postId);
    UUID comment(UUID postId, UUID userId, UUID parentCommentId, String content);
}
