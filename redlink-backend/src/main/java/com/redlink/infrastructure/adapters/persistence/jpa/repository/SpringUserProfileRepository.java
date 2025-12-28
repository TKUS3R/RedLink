package com.redlink.infrastructure.adapters.persistence.jpa.repository;

import com.redlink.infrastructure.adapters.persistence.jpa.entity.UserProfileJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SpringUserProfileRepository extends JpaRepository<UserProfileJpaEntity, UUID> {
    Optional<UserProfileJpaEntity> findByUserId(UUID userId);
}
