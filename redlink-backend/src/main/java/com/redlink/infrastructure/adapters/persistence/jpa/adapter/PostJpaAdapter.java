package com.redlink.infrastructure.adapters.persistence.jpa.adapter;

import com.redlink.application.ports.out.PostRepositoryPort;
import com.redlink.infrastructure.adapters.persistence.jpa.adapter.mapper.PostMapper;
import com.redlink.infrastructure.adapters.persistence.jpa.repository.SpringPostRepository;
import com.redlink.model.post.Post;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class PostJpaAdapter implements PostRepositoryPort {

    private final SpringPostRepository repo;

    public PostJpaAdapter(SpringPostRepository repo) {
        this.repo = repo;
    }

    @Override
    public Optional<Post> findById(UUID id) {
        return repo.findById(id).map(PostMapper::toDomain);
    }

    @Override
    public List<Post> findLatest(int limit) {
        return repo.findAllByOrderByCreatedAtDesc(PageRequest.of(0, limit))
                .stream().map(PostMapper::toDomain).toList();
    }

    @Override
    public Post save(Post post) {
        return PostMapper.toDomain(repo.save(PostMapper.toJpa(post)));
    }
}
