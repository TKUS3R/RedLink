package com.redlink.model.post;

import com.redlink.model.common.EntityStatus;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;


public class Post {

    private final UUID id;
    private final UUID authorId;

    private String content;
    private PostVisibility visibility;
    private EntityStatus status;

    private final Instant createdAt;
    private Instant updatedAt;

    public Post(UUID id,
                UUID authorId,
                String content,
                PostVisibility visibility,
                EntityStatus status,
                Instant createdAt,
                Instant updatedAt) {

        this.id = Objects.requireNonNull(id, "id");
        this.authorId = Objects.requireNonNull(authorId, "authorId");
        this.content = Objects.requireNonNull(content, "content");
        this.visibility = Objects.requireNonNull(visibility, "visibility");
        this.status = Objects.requireNonNull(status, "status");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt");
    }

    public static Post create(UUID authorId, String content, PostVisibility visibility) {
        Instant now = Instant.now();
        return new Post(
                UUID.randomUUID(),
                authorId,
                content,
                visibility == null ? PostVisibility.PUBLIC : visibility,
                EntityStatus.ACTIVE,
                now,
                now
        );
    }

    public void editContent(String content) {
        this.content = Objects.requireNonNull(content, "content");
        touch();
    }

    public void changeVisibility(PostVisibility visibility) {
        this.visibility = Objects.requireNonNull(visibility, "visibility");
        touch();
    }

    public void archive() {
        this.status = EntityStatus.ARCHIVED;
        touch();
    }

    public void delete() {
        this.status = EntityStatus.DELETED;
        touch();
    }

    private void touch() {
        this.updatedAt = Instant.now();
    }

    public UUID getId() { return id; }
    public UUID getAuthorId() { return authorId; }
    public String getContent() { return content; }
    public PostVisibility getVisibility() { return visibility; }
    public EntityStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
