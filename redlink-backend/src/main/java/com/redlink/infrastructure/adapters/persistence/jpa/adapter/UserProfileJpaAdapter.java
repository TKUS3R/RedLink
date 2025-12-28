package com.redlink.infrastructure.adapters.persistence.jpa.adapter;

import com.redlink.application.ports.out.UserProfileRepositoryPort;
import com.redlink.infrastructure.adapters.persistence.jpa.entity.UserProfileJpaEntity;
import com.redlink.infrastructure.adapters.persistence.jpa.repository.SpringUserProfileRepository;
import com.redlink.model.user.UserProfile;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class UserProfileJpaAdapter implements UserProfileRepositoryPort {

    private final SpringUserProfileRepository repo;

    public UserProfileJpaAdapter(SpringUserProfileRepository repo) {
        this.repo = repo;
    }

    @Override
    public Optional<UserProfile> findByUserId(UUID userId) {
        return repo.findByUserId(userId).map(this::toDomain);
    }

    @Override
    public UserProfile save(UserProfile profile) {
        return toDomain(repo.save(toJpa(profile)));
    }

    private UserProfile toDomain(UserProfileJpaEntity e) {
        return new UserProfile(
                e.getId(),
                e.getUserId(),
                e.getDisplayName(),
                e.getBio(),
                e.getAvatarUrl(),
                e.getWebsite(),
                e.getLocation(),
                e.getCreatedAt(),
                e.getUpdatedAt()
        );
    }

    private UserProfileJpaEntity toJpa(UserProfile p) {
        UserProfileJpaEntity e = new UserProfileJpaEntity();
        e.setId(p.getId());
        e.setUserId(p.getUserId());
        e.setDisplayName(p.getDisplayName());
        e.setBio(p.getBio());
        e.setAvatarUrl(p.getAvatarUrl());
        e.setWebsite(p.getWebsite());
        e.setLocation(p.getLocation());
        e.setCreatedAt(p.getCreatedAt());
        e.setUpdatedAt(p.getUpdatedAt());
        return e;
    }
}
