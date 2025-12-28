package com.redlink.model.interaction;

import com.redlink.model.common.EntityStatus;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Comment {

    private final UUID id;
    private final UUID postId;
    private final UUID authorId;
    private final UUID parentCommentId; // nullable

    private String content;
    private EntityStatus status;

    private final Instant createdAt;
    private Instant updatedAt;

    public Comment(UUID id,
                   UUID postId,
                   UUID authorId,
                   UUID parentCommentId,
                   String content,
                   EntityStatus status,
                   Instant createdAt,
                   Instant updatedAt) {

        this.id = Objects.requireNonNull(id, "id");
        this.postId = Objects.requireNonNull(postId, "postId");
        this.authorId = Objects.requireNonNull(authorId, "authorId");
        this.parentCommentId = parentCommentId; // nullable
        this.content = Objects.requireNonNull(content, "content");
        this.status = Objects.requireNonNull(status, "status");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt");
    }

    public static Comment create(UUID postId, UUID authorId, UUID parentCommentId, String content) {
        Instant now = Instant.now();
        return new Comment(
                UUID.randomUUID(),
                postId,
                authorId,
                parentCommentId,
                content,
                EntityStatus.ACTIVE,
                now,
                now
        );
    }

    public void edit(String content) {
        this.content = Objects.requireNonNull(content, "content");
        this.updatedAt = Instant.now();
    }

    public void delete() {
        this.status = EntityStatus.DELETED;
        this.updatedAt = Instant.now();
    }

    public UUID getId() { return id; }
    public UUID getPostId() { return postId; }
    public UUID getAuthorId() { return authorId; }
    public UUID getParentCommentId() { return parentCommentId; }
    public String getContent() { return content; }
    public EntityStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
