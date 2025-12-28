package com.redlink.infrastructure.adapters.persistence.jpa.adapter;

import com.redlink.application.ports.out.UserRepositoryPort;
import com.redlink.infrastructure.adapters.persistence.jpa.adapter.mapper.UserMapper;
import com.redlink.infrastructure.adapters.persistence.jpa.repository.SpringUserRepository;
import com.redlink.model.user.User;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class UserJpaAdapter implements UserRepositoryPort {

    private final SpringUserRepository repo;

    public UserJpaAdapter(SpringUserRepository repo) {
        this.repo = repo;
    }

    @Override
    public Optional<User> findById(UUID id) {
        return repo.findById(id).map(UserMapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return repo.findByEmail(email).map(UserMapper::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return repo.findByUsername(username).map(UserMapper::toDomain);
    }

    @Override
    public User save(User user) {
        return UserMapper.toDomain(repo.save(UserMapper.toJpa(user)));
    }
}
