package com.redlink.infrastructure.adapters.persistence.jpa.adapter.mapper;

import com.redlink.infrastructure.adapters.persistence.jpa.entity.PostJpaEntity;
import com.redlink.model.common.EntityStatus;
import com.redlink.model.post.Post;
import com.redlink.model.post.PostVisibility;

public final class PostMapper {

    private PostMapper() {}

    public static Post toDomain(PostJpaEntity e) {
        return new Post(
                e.getId(),
                e.getAuthorId(),
                e.getContent(),
                PostVisibility.valueOf(e.getVisibility()),
                EntityStatus.valueOf(e.getStatus()),
                e.getCreatedAt(),
                e.getUpdatedAt()
        );
    }

    public static PostJpaEntity toJpa(Post p) {
        PostJpaEntity e = new PostJpaEntity();
        e.setId(p.getId());
        e.setAuthorId(p.getAuthorId());
        e.setContent(p.getContent());
        e.setVisibility(p.getVisibility().name());
        e.setStatus(p.getStatus().name());
        e.setCreatedAt(p.getCreatedAt());
        e.setUpdatedAt(p.getUpdatedAt());
        return e;
    }
}
