package com.redlink.application.service;

import com.redlink.application.ports.in.InteractionUseCase;
import com.redlink.application.ports.out.CommentRepositoryPort;
import com.redlink.application.ports.out.PostLikeRepositoryPort;
import com.redlink.application.ports.out.PostRepositoryPort;
import com.redlink.application.ports.out.UserRepositoryPort;
import com.redlink.model.interaction.Comment;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class InteractionService implements InteractionUseCase {

    private final PostRepositoryPort postRepository;
    private final UserRepositoryPort userRepository;
    private final PostLikeRepositoryPort likeRepository;
    private final CommentRepositoryPort commentRepository;

    public InteractionService(PostRepositoryPort postRepository,
                              UserRepositoryPort userRepository,
                              PostLikeRepositoryPort likeRepository,
                              CommentRepositoryPort commentRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.likeRepository = likeRepository;
        this.commentRepository = commentRepository;
    }

    @Override
    public void like(UUID userId, UUID postId) {
        userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        postRepository.findById(postId).orElseThrow(() -> new IllegalArgumentException("Post not found"));

        if (!likeRepository.existsByUserIdAndPostId(userId, postId)) {
            likeRepository.saveLike(userId, postId);
        }
    }

    @Override
    public void unlike(UUID userId, UUID postId) {
        likeRepository.deleteByUserIdAndPostId(userId, postId);
    }

    @Override
    public UUID comment(UUID postId, UUID userId, UUID parentCommentId, String content) {
        userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        postRepository.findById(postId).orElseThrow(() -> new IllegalArgumentException("Post not found"));

        Comment c = Comment.create(postId, userId, parentCommentId, content);
        return commentRepository.save(c).getId();
    }
}
