package com.redlink.model.user;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class User {

    private final UUID id;
    private String email;
    private String username;
    private String passwordHash;

    private UserRole role;
    private UserStatus status;

    private final Instant createdAt;
    private Instant updatedAt;

    public User(UUID id,
                String email,
                String username,
                String passwordHash,
                UserRole role,
                UserStatus status,
                Instant createdAt,
                Instant updatedAt) {

        this.id = Objects.requireNonNull(id, "id");
        this.email = Objects.requireNonNull(email, "email");
        this.username = Objects.requireNonNull(username, "username");
        this.passwordHash = Objects.requireNonNull(passwordHash, "passwordHash");
        this.role = Objects.requireNonNull(role, "role");
        this.status = Objects.requireNonNull(status, "status");
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt");
    }

    public static User newUser(String email, String username, String passwordHash) {
        Instant now = Instant.now();
        return new User(
                UUID.randomUUID(),
                email,
                username,
                passwordHash,
                UserRole.USER,
                UserStatus.ACTIVE,
                now,
                now
        );
    }

    public void changeEmail(String email) {
        this.email = Objects.requireNonNull(email, "email");
        touch();
    }

    public void changeUsername(String username) {
        this.username = Objects.requireNonNull(username, "username");
        touch();
    }

    public void changePasswordHash(String passwordHash) {
        this.passwordHash = Objects.requireNonNull(passwordHash, "passwordHash");
        touch();
    }

    public void disable() {
        this.status = UserStatus.DISABLED;
        touch();
    }

    public void ban() {
        this.status = UserStatus.BANNED;
        touch();
    }

    public void makeAdmin() {
        this.role = UserRole.ADMIN;
        touch();
    }

    private void touch() {
        this.updatedAt = Instant.now();
    }

    public UUID getId() { return id; }
    public String getEmail() { return email; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public UserRole getRole() { return role; }
    public UserStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User other)) return false;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
