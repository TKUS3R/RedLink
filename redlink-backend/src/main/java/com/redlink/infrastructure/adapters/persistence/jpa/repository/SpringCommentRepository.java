package com.redlink.infrastructure.adapters.persistence.jpa.repository;

import com.redlink.infrastructure.adapters.persistence.jpa.entity.CommentJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringCommentRepository extends JpaRepository<CommentJpaEntity, UUID> {
    List<CommentJpaEntity> findByPostIdOrderByCreatedAtAsc(UUID postId);
}
