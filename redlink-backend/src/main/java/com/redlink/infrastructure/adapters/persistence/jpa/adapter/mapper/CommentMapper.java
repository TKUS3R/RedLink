package com.redlink.infrastructure.adapters.persistence.jpa.adapter.mapper;

import com.redlink.infrastructure.adapters.persistence.jpa.entity.CommentJpaEntity;
import com.redlink.model.common.EntityStatus;
import com.redlink.model.interaction.Comment;

public final class CommentMapper {

    private CommentMapper() {}

    public static Comment toDomain(CommentJpaEntity e) {
        return new Comment(
                e.getId(),
                e.getPostId(),
                e.getAuthorId(),
                e.getParentCommentId(),
                e.getContent(),
                EntityStatus.valueOf(e.getStatus()),
                e.getCreatedAt(),
                e.getUpdatedAt()
        );
    }

    public static CommentJpaEntity toJpa(Comment c) {
        CommentJpaEntity e = new CommentJpaEntity();
        e.setId(c.getId());
        e.setPostId(c.getPostId());
        e.setAuthorId(c.getAuthorId());
        e.setParentCommentId(c.getParentCommentId());
        e.setContent(c.getContent());
        e.setStatus(c.getStatus().name());
        e.setCreatedAt(c.getCreatedAt());
        e.setUpdatedAt(c.getUpdatedAt());
        return e;
    }
}
