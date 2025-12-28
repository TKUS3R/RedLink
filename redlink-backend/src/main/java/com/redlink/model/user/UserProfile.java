package com.redlink.model.user;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class UserProfile {

    private final UUID id;
    private final UUID userId;

    private String displayName;
    private String bio;
    private String avatarUrl;
    private String website;
    private String location;

    private final Instant createdAt;
    private Instant updatedAt;

    public UserProfile(UUID id,
                       UUID userId,
                       String displayName,
                       String bio,
                       String avatarUrl,
                       String website,
                       String location,
                       Instant createdAt,
                       Instant updatedAt) {

        this.id = Objects.requireNonNull(id, "id");
        this.userId = Objects.requireNonNull(userId, "userId");
        this.displayName = displayName;
        this.bio = bio;
        this.avatarUrl = avatarUrl;
        this.website = website;
        this.location = location;
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt");
    }

    public static UserProfile newProfile(UUID userId) {
        Instant now = Instant.now();
        return new UserProfile(
                UUID.randomUUID(),
                userId,
                null,
                null,
                null,
                null,
                null,
                now,
                now
        );
    }

    public void update(String displayName, String bio, String avatarUrl, String website, String location) {
        this.displayName = displayName;
        this.bio = bio;
        this.avatarUrl = avatarUrl;
        this.website = website;
        this.location = location;
        this.updatedAt = Instant.now();
    }

    public UUID getId() { return id; }
    public UUID getUserId() { return userId; }
    public String getDisplayName() { return displayName; }
    public String getBio() { return bio; }
    public String getAvatarUrl() { return avatarUrl; }
    public String getWebsite() { return website; }
    public String getLocation() { return location; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
