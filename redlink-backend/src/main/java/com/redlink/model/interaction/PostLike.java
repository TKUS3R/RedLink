package com.redlink.model.interaction;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class PostLike {

    private final UUID id;
    private final UUID userId;
    private final UUID postId;
    private final Instant createdAt;

    public PostLike(UUID id, UUID userId, UUID postId, Instant createdAt) {
        this.id = Objects.requireNonNull(id, "id");
        this.userId = Objects.requireNonNull(userId, "userId");
        this.postId = Objects.requireNonNull(postId, "postId");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
    }

    public static PostLike create(UUID userId, UUID postId) {
        return new PostLike(UUID.randomUUID(), userId, postId, Instant.now());
    }

    public UUID getId() { return id; }
    public UUID getUserId() { return userId; }
    public UUID getPostId() { return postId; }
    public Instant getCreatedAt() { return createdAt; }
}
