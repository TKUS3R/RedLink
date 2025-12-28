package com.redlink.infrastructure.adapters.persistence.jpa.repository;

import com.redlink.infrastructure.adapters.persistence.jpa.entity.PostJpaEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringPostRepository extends JpaRepository<PostJpaEntity, UUID> {
    List<PostJpaEntity> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
