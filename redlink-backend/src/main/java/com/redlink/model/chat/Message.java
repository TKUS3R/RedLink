package com.redlink.model.chat;

import com.redlink.model.common.MessageStatus;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Message {

    private final UUID id;
    private final UUID conversationId;
    private final UUID senderId;

    private String content;
    private MessageStatus status;
    private final Instant createdAt;

    public Message(UUID id,
                   UUID conversationId,
                   UUID senderId,
                   String content,
                   MessageStatus status,
                   Instant createdAt) {

        this.id = Objects.requireNonNull(id, "id");
        this.conversationId = Objects.requireNonNull(conversationId, "conversationId");
        this.senderId = Objects.requireNonNull(senderId, "senderId");
        this.content = Objects.requireNonNull(content, "content");
        this.status = Objects.requireNonNull(status, "status");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
    }

    public static Message send(UUID conversationId, UUID senderId, String content) {
        return new Message(UUID.randomUUID(), conversationId, senderId, content, MessageStatus.SENT, Instant.now());
    }

    public void markDelivered() {
        if (status == MessageStatus.SENT) this.status = MessageStatus.DELIVERED;
    }

    public void markRead() {
        if (status == MessageStatus.SENT || status == MessageStatus.DELIVERED) this.status = MessageStatus.READ;
    }

    public void delete() {
        this.status = MessageStatus.DELETED;
        this.content = "";
    }

    public UUID getId() { return id; }
    public UUID getConversationId() { return conversationId; }
    public UUID getSenderId() { return senderId; }
    public String getContent() { return content; }
    public MessageStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
}
