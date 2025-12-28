package com.redlink.infrastructure.adapters.persistence.jpa.adapter.mapper;

import com.redlink.model.user.User;
import com.redlink.model.user.UserRole;
import com.redlink.model.user.UserStatus;
import com.redlink.infrastructure.adapters.persistence.jpa.entity.UserJpaEntity;

public final class UserMapper {

    private UserMapper() {}

    public static User toDomain(UserJpaEntity e) {
        return new User(
                e.getId(),
                e.getEmail(),
                e.getUsername(),
                e.getPasswordHash(),
                UserRole.valueOf(e.getRole()),
                UserStatus.valueOf(e.getStatus()),
                e.getCreatedAt(),
                e.getUpdatedAt()
        );
    }

    public static UserJpaEntity toJpa(User u) {
        UserJpaEntity e = new UserJpaEntity();
        e.setId(u.getId());
        e.setEmail(u.getEmail());
        e.setUsername(u.getUsername());
        e.setPasswordHash(u.getPasswordHash());
        e.setRole(u.getRole().name());
        e.setStatus(u.getStatus().name());
        e.setCreatedAt(u.getCreatedAt());
        e.setUpdatedAt(u.getUpdatedAt());
        return e;
    }
}
