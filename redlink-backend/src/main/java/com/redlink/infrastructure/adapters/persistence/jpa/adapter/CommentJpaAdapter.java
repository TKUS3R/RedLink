package com.redlink.infrastructure.adapters.persistence.jpa.adapter;

import com.redlink.application.ports.out.CommentRepositoryPort;
import com.redlink.infrastructure.adapters.persistence.jpa.adapter.mapper.CommentMapper;
import com.redlink.infrastructure.adapters.persistence.jpa.repository.SpringCommentRepository;
import com.redlink.model.interaction.Comment;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class CommentJpaAdapter implements CommentRepositoryPort {

    private final SpringCommentRepository repo;

    public CommentJpaAdapter(SpringCommentRepository repo) {
        this.repo = repo;
    }

    @Override
    public Optional<Comment> findById(UUID id) {
        return repo.findById(id).map(CommentMapper::toDomain);
    }

    @Override
    public List<Comment> findByPostId(UUID postId) {
        return repo.findByPostIdOrderByCreatedAtAsc(postId)
                .stream().map(CommentMapper::toDomain).toList();
    }

    @Override
    public Comment save(Comment comment) {
        return CommentMapper.toDomain(repo.save(CommentMapper.toJpa(comment)));
    }
}
