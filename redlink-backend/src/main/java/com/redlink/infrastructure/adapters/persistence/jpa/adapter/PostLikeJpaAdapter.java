package com.redlink.infrastructure.adapters.persistence.jpa.adapter;

import com.redlink.application.ports.out.PostLikeRepositoryPort;
import com.redlink.infrastructure.adapters.persistence.jpa.entity.PostLikeJpaEntity;
import com.redlink.infrastructure.adapters.persistence.jpa.repository.SpringPostLikeRepository;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Component
public class PostLikeJpaAdapter implements PostLikeRepositoryPort {

    private final SpringPostLikeRepository repo;

    public PostLikeJpaAdapter(SpringPostLikeRepository repo) {
        this.repo = repo;
    }

    @Override
    public boolean existsByUserIdAndPostId(UUID userId, UUID postId) {
        return repo.existsByUserIdAndPostId(userId, postId);
    }

    @Override
    public UUID saveLike(UUID userId, UUID postId) {
        PostLikeJpaEntity e = new PostLikeJpaEntity();
        e.setId(UUID.randomUUID());
        e.setUserId(userId);
        e.setPostId(postId);
        e.setCreatedAt(Instant.now());
        return repo.save(e).getId();
    }

    @Override
    public void deleteByUserIdAndPostId(UUID userId, UUID postId) {
        repo.deleteByUserIdAndPostId(userId, postId);
    }

    @Override
    public Optional<UUID> findLikeId(UUID userId, UUID postId) {
        return repo.findByUserIdAndPostId(userId, postId).map(PostLikeJpaEntity::getId);
    }
}
