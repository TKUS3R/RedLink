package com.redlink.infrastructure.adapters.persistence.jpa.repository;

import com.redlink.infrastructure.adapters.persistence.jpa.entity.PostLikeJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SpringPostLikeRepository extends JpaRepository<PostLikeJpaEntity, UUID> {
    boolean existsByUserIdAndPostId(UUID userId, UUID postId);
    Optional<PostLikeJpaEntity> findByUserIdAndPostId(UUID userId, UUID postId);
    void deleteByUserIdAndPostId(UUID userId, UUID postId);
}
