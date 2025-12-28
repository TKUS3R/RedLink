package com.redlink.application.ports.out;

import com.redlink.model.user.UserProfile;

import java.util.Optional;
import java.util.UUID;

public interface UserProfileRepositoryPort {
    Optional<UserProfile> findByUserId(UUID userId);
    UserProfile save(UserProfile profile);
}
