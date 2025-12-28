package com.redlink.model.chat;

import com.redlink.model.common.MemberRole;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class ConversationMember {

    private final UUID id;
    private final UUID conversationId;
    private final UUID userId;
    private MemberRole role;
    private final Instant joinedAt;

    public ConversationMember(UUID id, UUID conversationId, UUID userId, MemberRole role, Instant joinedAt) {
        this.id = Objects.requireNonNull(id, "id");
        this.conversationId = Objects.requireNonNull(conversationId, "conversationId");
        this.userId = Objects.requireNonNull(userId, "userId");
        this.role = Objects.requireNonNull(role, "role");
        this.joinedAt = Objects.requireNonNull(joinedAt, "joinedAt");
    }

    public static ConversationMember create(UUID conversationId, UUID userId, MemberRole role) {
        return new ConversationMember(UUID.randomUUID(), conversationId, userId, role, Instant.now());
    }

    public void changeRole(MemberRole role) {
        this.role = Objects.requireNonNull(role, "role");
    }

    public UUID getId() { return id; }
    public UUID getConversationId() { return conversationId; }
    public UUID getUserId() { return userId; }
    public MemberRole getRole() { return role; }
    public Instant getJoinedAt() { return joinedAt; }
}
