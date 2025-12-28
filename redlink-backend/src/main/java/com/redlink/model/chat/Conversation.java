package com.redlink.model.chat;

import com.redlink.model.common.ConversationType;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Conversation {

    private final UUID id;
    private ConversationType type;
    private String title; // nullable (para groups)
    private final Instant createdAt;

    public Conversation(UUID id, ConversationType type, String title, Instant createdAt) {
        this.id = Objects.requireNonNull(id, "id");
        this.type = Objects.requireNonNull(type, "type");
        this.title = title;
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
    }

    public static Conversation direct() {
        return new Conversation(UUID.randomUUID(), ConversationType.DIRECT, null, Instant.now());
    }

    public static Conversation group(String title) {
        return new Conversation(UUID.randomUUID(), ConversationType.GROUP, title, Instant.now());
    }

    public void rename(String title) {
        this.title = title;
    }

    public UUID getId() { return id; }
    public ConversationType getType() { return type; }
    public String getTitle() { return title; }
    public Instant getCreatedAt() { return createdAt; }
}
